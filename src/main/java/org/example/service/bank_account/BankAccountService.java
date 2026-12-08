package org.example.service.bank_account;


import com.github.benmanes.caffeine.cache.Cache;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.example.DataAccessException;
import org.example.domain.BankAccount;
import org.example.dto.BankAccountState;
import org.example.repo.BankAccountRepository;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

import static org.example.domain.ResultOperation.SUCCESS;
import static org.example.util.Constants.CLIENTS_CACHE;
import static org.example.util.Constants.RICH_CLIENT_CACHE;
import static org.example.util.LoggingUtils.loggingMoneyTransfer;
import static org.example.util.TaskSimulateWork.simulateCpuWorkWithCancelIfInterrupted;

@Slf4j
@Service
public class BankAccountService {
    private final BankAccountRepository bankAccountRepository;
    private final Object monitor = new Object();
    private final Cache<String, BankAccountState> fallbackCache;
    private final RedisTemplate<String, Object> redisTemplate;
    @PersistenceContext
    private EntityManager entityManager;

    public BankAccountService(BankAccountRepository bankAccountRepository, CacheManager cacheManager, RedisTemplate<String, Object> template) {
        this.bankAccountRepository = bankAccountRepository;
        Cache rawCache = ((CaffeineCache) cacheManager.getCache(CLIENTS_CACHE)).getNativeCache();
        this.fallbackCache = (Cache<String, BankAccountState>) rawCache;
        this.redisTemplate = template;
    }

    @Transactional
    public BankAccount getAccount(String accountNumber) {
        Optional<BankAccount> account = bankAccountRepository.findById(accountNumber);
        return account.orElseThrow(() -> new NoSuchElementException("Счёт не найден: " + accountNumber));
    }

    public Optional<BankAccount> getAccountOpt(String accountNumber) {
        return bankAccountRepository.findById(accountNumber);
    }

    public void transfer(String accountFrom, String accountTo, double amount) {
        BankAccount from = getAccount(accountFrom);
        BankAccount to = getAccount(accountTo);

        if (from.getBalance() < amount) {
            throw new RuntimeException("Недостаточно средств " + accountFrom);
        }

        setTransferAmountAndSave(amount, from, to);
    }


    public long count() {
        return bankAccountRepository.count();
    }

    @Transactional
    public void saveAll(List<BankAccount> accounts) {
        for (BankAccount account : accounts) {
            entityManager.persist(account);
        }

        for (BankAccount account : accounts) {

            if (account.getAccountInfo() != null) {
                entityManager.persist(account.getAccountInfo());
            }

            if (account.getAccountRisk() != null) {
                entityManager.persist(account.getAccountRisk());
            }
        }

        entityManager.flush();
    }


    public List<BankAccount> findAll() {
        return bankAccountRepository.findAll();
    }

    public void transferWithDoubleSync(String fromAcc, String toAcc, double amount) {

        String first = fromAcc.compareTo(toAcc) < 0 ? fromAcc : toAcc;
        String second = fromAcc.compareTo(toAcc) < 0 ? toAcc : fromAcc;

        synchronized (first.intern()) {
            synchronized (second.intern()) {
                BankAccount from = getAccount(fromAcc);
                BankAccount to = getAccount(toAcc);

                if (from.getBalance() < amount) {
                    throw new RuntimeException("Недостаточно средств " + from);
                }

                setTransferAmountAndSave(amount, from, to);

            }
        }
        loggingMoneyTransfer(fromAcc, toAcc, amount);
    }


    public void transferForStreamBlockOneMonitor(String from, String to, double amount) {
        synchronized (monitor) {

            BankAccount fromAcc = getAccount(from);
            BankAccount toAcc = getAccount(to);

            if (fromAcc.getBalance() < amount) {
                throw new RuntimeException("Недостаточно средств: " + from);
            }

            setTransferAmountAndSave(amount, fromAcc, toAcc);

            loggingMoneyTransfer(from, to, amount);
        }
    }

    private void setTransferAmountAndSave(double amount, BankAccount from, BankAccount to) {
        double newFromBalance = Math.round((from.getBalance() - amount) * 100.0) / 100.0;
        double newToBalance = Math.round((to.getBalance() + amount) * 100.0) / 100.0;

        from.setBalance(newFromBalance);
        to.setBalance(newToBalance);
        bankAccountRepository.save(from);
        bankAccountRepository.save(to);
    }


    public void transferWithDeadlock(String fromAcc, String toAcc, double amount) throws InterruptedException {

        synchronized (fromAcc.intern()) {
            log.info("{} ,захватил {}", Thread.currentThread().getName(), fromAcc);

            Thread.sleep(100);

            log.info("{} ,пытается захватить {}", Thread.currentThread().getName(), toAcc);

            synchronized (toAcc.intern()) {
                BankAccount from = getAccount(fromAcc);
                BankAccount to = getAccount(toAcc);

                if (from.getBalance() < amount) {
                    throw new RuntimeException("Недостаточно средств " + from);
                }

                setTransferAmountAndSave(amount, from, to);

                loggingMoneyTransfer(fromAcc, toAcc, amount);
            }
        }
    }

    public void save(BankAccount account) {
        bankAccountRepository.save(account);
    }

    public List<BankAccount> findByBalanceGreaterThan(double threshold) {
        return bankAccountRepository.findByBalanceGreaterThan(threshold);
    }

    public List<BankAccount> findByBalanceLessThan(double threshold) {
        return bankAccountRepository.findByBalanceLessThan(threshold);
    }

    public List<BankAccount> findAllWithException() {
        throw new RuntimeException("Сбой сети при подключении к бд");
    }

    public List<BankAccount> findAllWithSleep() {
        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return bankAccountRepository.findAll();

    }

    public List<BankAccount> findAllWithCpuWork() {
        var result = simulateCpuWorkWithCancelIfInterrupted(7000);

        if (result == SUCCESS) {
            return bankAccountRepository.findAll();
        }
        return Collections.emptyList();
    }

    @Cacheable(value = CLIENTS_CACHE, key = "#accNum")
    public BankAccountState getClientBalanceByAccCaffeine(String accNum) {
        log.info("Fetch account {}, from DB, cache miss", accNum);
        var acc = getAccount(accNum);
        return toDto(acc);
    }


    private BankAccountState toDto(BankAccount acc) {
        return new BankAccountState(acc.getAccountNumber(), acc.getBalance());
    }

    @Transactional
    @CacheEvict(value = CLIENTS_CACHE, key = "#accNum")
    public BankAccountState updateClientBalanceByAccCaffeine(String accNum, double amount) {
        var acc = getAccount(accNum);
        acc.setBalance(amount);
        return toDto(acc);
    }

    @Caching(
            cacheable = @Cacheable(CLIENTS_CACHE),
            put = @CachePut(cacheNames = RICH_CLIENT_CACHE, condition = "#result.balance>10000")
    )
    public BankAccountState getClientBalanceByAccCaffeineRich(String accNum) {
        log.info("Fetch account {}, from DB, cache miss", accNum);
        var acc = getAccount(accNum);
        return toDto(acc);
    }

    public BankAccountState getClientBalanceByAccCaffeineFallback(String accNum) {
        try {

            BankAccount acc = bankAccountRepository.findByAccountNumberFallback(accNum);

            if (acc == null) {
                throw new EntityNotFoundException("entity not found");
            }
            var fresh = toDto(acc);

            fallbackCache.put(fresh.accountNumber(), fresh);
            return fresh;
        } catch (DataAccessException | EntityNotFoundException e) {
            log.error("error ,step to cache {}", e.getMessage());
            var bankAccState = fallbackCache.getIfPresent(accNum);
            if (bankAccState != null) {
                return bankAccState;
            }
            log.error("Error get acc from fallback cache, ", e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public BankAccountState saveRedis(String accNum, double amount) {

        var state = new BankAccountState(accNum, amount);

        String cacheKey = "client" + ":" + accNum;

        redisTemplate.opsForValue().set(cacheKey, state, 60, TimeUnit.SECONDS);

        return state;
    }

    @Transactional
    public BankAccount findByAccNumForUpdate(String accNum){
        return bankAccountRepository.findByAccNumForUpdate(accNum)
                .orElseThrow(()-> new NoSuchElementException("Счёт не найден: " + accNum));
    }
}
