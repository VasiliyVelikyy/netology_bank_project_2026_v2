package org.example.repo;

import org.example.DataAccessException;
import org.example.domain.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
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
}
