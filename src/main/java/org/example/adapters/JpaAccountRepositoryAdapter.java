package org.example.adapters;

import lombok.RequiredArgsConstructor;
import org.example.domain.BankAccount;
import org.example.ports.AccountRepositoryPort;
import org.example.repo.BankAccountRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class JpaAccountRepositoryAdapter implements AccountRepositoryPort {
    private final BankAccountRepository bankAccountRepository;

    @Override
    public List<BankAccount> findAllAccount() {
        return bankAccountRepository.findAll();
    }
}
