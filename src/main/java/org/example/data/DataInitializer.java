package org.example.data;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManagerFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.example.domain.AccountInfo;
import org.example.domain.AccountRisk;
import org.example.domain.BankAccount;
import org.example.domain.BankAccountProfile;
import org.example.repo.BankAccountProfileRepo;
import org.example.service.bank_account.BankAccountService;
import org.hibernate.SessionFactory;
import org.hibernate.stat.Statistics;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.example.util.Constants.ACCOUNT_COUNT;
import static org.example.util.Constants.GEN_PREFIX;
import static org.example.util.TimeUtil.evaluateExecutionTime;


@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {
    private final BankAccountService bankAccountService;
    private final BankAccountProfileRepo bankProfRepo;

    private final EntityManagerFactory entityManagerFactory;

    private final String[] currencies = {"USD", "EUR", "GBP", "CHF"};
    private final String[] statuses = {"ACTIVE", "BLOCKED", "CLOSED"};

    @PostConstruct
    public void init() {
//        long startTime = System.nanoTime();
//
//        List<BankAccount> accounts = IntStream.rangeClosed(9, ACCOUNT_COUNT)
//                .mapToObj(i -> {
//                    BankAccount account = new BankAccount(GEN_PREFIX + i, 1000.0);
//
//                    AccountInfo info = new AccountInfo();
//                    info.setCurrency(currencies[i % currencies.length]);
//                    info.setStatus(statuses[i % statuses.length]);
//                    info.setCreatedAt(LocalDateTime.now());
//                    info.setBankAccount(account);
//
//                    AccountRisk risk = new AccountRisk();
//                    risk.setRiskScore(i % 101);
//                    risk.setBankAccount(account);
//
//                    account.setAccountInfo(info);
//                    account.setAccountRisk(risk);
//                    return account;
//                })
//                .collect(Collectors.toList());
//
//        long infoCount = accounts.stream()
//                .filter(a -> a.getAccountInfo() != null)
//                .count();
//
//        long riskCount = accounts.stream()
//                .filter(a -> a.getAccountRisk() != null)
//                .count();
//
//        System.out.println("Accounts: " + accounts.size());
//        System.out.println("AccountInfo: " + infoCount);
//        System.out.println("AccountRisk: " + riskCount);
//
//
//        bankAccountService.saveAll(accounts);


        initMongoData();
        log.info("Инициализировано {},  счетов.", ACCOUNT_COUNT);
     //   evaluateExecutionTime(startTime);

        printStatistics();
    }


    public void printStatistics() {
        SessionFactory sessionFactory =
                entityManagerFactory.unwrap(SessionFactory.class);

        Statistics statistics = sessionFactory.getStatistics();

        log.info("Hibernate Stats | Inserts: {} | Prepared statements: {} | Flushes: {} | Transactions: {}",
                statistics.getEntityInsertCount(),
                statistics.getPrepareStatementCount(),
                statistics.getFlushCount(),
                statistics.getTransactionCount());
    }

    public void initMongoData() {
        bankProfRepo.deleteAll();

        List<BankAccountProfile> profiles = new ArrayList<>(List.of(
                buildProfile("ACC001", 100000.0, "USD", "ACTIVE", 20),
                buildProfile("ACC002", 500000.0, "EUR", "ACTIVE", 85),
                buildProfile("ACC003", 100000.0, "USD", "BLOCKED", 90),
                buildProfile("ACC004", 100000.0, "GBP", "ACTIVE", 10),
                buildProfile("ACC005", 150000.0, "CHF", "ACTIVE", 35),
                buildProfile("ACC006", 750000.0, "USD", "CLOSED", 0),
                buildProfile("ACC007", 300000.0, "USD", "ACTIVE", 50),
                buildProfile("ACC008", 100000.0, "EUR", "ACTIVE", 25)
        ));


        IntStream.rangeClosed(9, 8 + ACCOUNT_COUNT)
                .mapToObj(i -> buildProfile(
                        GEN_PREFIX + i,
                        1000.0 + (i * 37L % 100_000),
                        currencies[i % currencies.length],
                        statuses[i % statuses.length],
                        i % 101
                ))
                .forEach(profiles::add);
        bankProfRepo.saveAll(profiles);
    }

    private BankAccountProfile buildProfile(String number, double balance,
                                            String currency, String status, int riskScore) {
        BankAccountProfile p = new BankAccountProfile();
        p.setAccountNumber(number);
        p.setBalance(balance);
        p.setCurrency(currency);
        p.setStatus(status);
        p.setRiskScore(riskScore);
        return p;
    }
}