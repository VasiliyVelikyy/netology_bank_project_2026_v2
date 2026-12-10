package org.example.service.db_problem;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.domain.BankAccount;
import org.example.dto.BankAccountDto;
import org.example.repo.BankAccountRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.example.domain.BankAccount.ACCOUNT_NUMBER;
import static org.example.util.TimeUtil.evaluateExecutionTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class JpaProblemsService {
    private final BankAccountRepository bankAccountRepository;

    public List<BankAccountDto> getAccountWithNPlusOne() {
        List<BankAccount> accounts = bankAccountRepository.findAll();
        return getBankAccDto(accounts);
    }

    public List<BankAccountDto> getAccountWithoutNPlusOne() {
        List<BankAccount> accounts = bankAccountRepository.findAllWithDetails();
        return getBankAccDto(accounts);
    }

    public List<BankAccountDto> getAccountByAccNumFilter(String status, int minRisk) {
        long start = System.nanoTime();

        var accounts = bankAccountRepository.findByStatusAndRisk(status, minRisk);

        evaluateExecutionTime(start);
        log.info("h2 filter status {}, minrisk {}, found {}", status, minRisk, accounts.size());

        return getBankAccDto(accounts);

    }

    private List<BankAccountDto> getBankAccDto(List<BankAccount> accounts) {
        return accounts.stream()
                .map(this::toDto)
                .toList();
    }

    private BankAccountDto toDto(BankAccount acc) {
        return new BankAccountDto(
                acc.getAccountNumber(),
                acc.getBalance(),
                acc.getAccountInfo() != null ? acc.getAccountInfo().getCurrency() : null,
                acc.getAccountInfo() != null ? acc.getAccountInfo().getStatus() : null,
                acc.getAccountRisk() != null ? acc.getAccountRisk().getRiskScore() : null);
    }


    public Page<BankAccountDto> getAccountPaginated(int page, int size, String sort, String direction) {
        int softPage = Math.max(page, 0);

        int safeSize = Math.clamp(size, 1, 100);

        String sortField = (sort == null || sort.isBlank()) ? ACCOUNT_NUMBER : sort;

        Sort.Direction sortDirection = "desc".equalsIgnoreCase(direction)
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(softPage, safeSize, Sort.by(sortDirection, sortField));

        Page<BankAccount> accountsPage = bankAccountRepository.findAll(pageable);
        return accountsPage.map(this::toDto);
    }
}