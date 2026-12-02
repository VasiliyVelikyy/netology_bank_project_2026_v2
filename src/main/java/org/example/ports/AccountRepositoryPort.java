package org.example.ports;

import org.example.domain.BankAccount;

import java.util.List;

public interface AccountRepositoryPort {
    List<BankAccount> findAllAccount();
}
