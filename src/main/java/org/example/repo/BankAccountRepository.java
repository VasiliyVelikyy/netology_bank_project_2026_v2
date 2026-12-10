package org.example.repo;

import jakarta.persistence.LockModeType;
import org.example.DataAccessException;
import org.example.domain.BankAccount;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
    AtomicInteger count = new AtomicInteger(0);

    BankAccount getAllByAccountNumber(String accountNumber);

    BankAccount findByAccountNumber(String accountNumber);

    List<BankAccount> findByBalanceGreaterThan(double threshold);

    List<BankAccount> findByBalanceLessThan(double threshold);

    default BankAccount findByAccountNumberFallback(String accNum) {
        count.incrementAndGet();

        if (count.get() == 2) {
            throw new DataAccessException("data access error");
        }
        return findByAccountNumber(accNum);
    }

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT b FROM BankAccount b WHERE b.accountNumber =:accountNumber")
    Optional<BankAccount> findByAccNumForUpdate(String accountNumber);


    @Query("SELECT b FROM BankAccount b " +
            "JOIN FETCH b.accountInfo " +
            "JOIN FETCH b.accountRisk")
    List<BankAccount> findAllWithDetails();


    @Query("SELECT b FROM BankAccount b " +
            "JOIN FETCH b.accountInfo ai " +
            "JOIN FETCH b.accountRisk ar " +
            "WHERE ai.status = :status AND ar.riskScore > :minRisk")
    List<BankAccount> findByStatusAndRisk(String status, int minRisk);


    @EntityGraph(attributePaths = {"accountInfo", "accountRisk"})
    Page<BankAccount> findAll(Pageable pageable);
}

