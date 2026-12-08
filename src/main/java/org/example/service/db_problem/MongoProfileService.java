package org.example.service.db_problem;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.domain.BankAccountProfile;
import org.example.dto.BankAccountDto;
import org.example.repo.BankAccountProfileRepo;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.example.util.TimeUtil.evaluateExecutionTime;

@Service
@RequiredArgsConstructor
@Slf4j
public class MongoProfileService {
    private final BankAccountProfileRepo bankAccountProfileRepo;

    public BankAccountDto getAccountByAccNum(String accountNumber) {
        long start = System.nanoTime();
        var profile = bankAccountProfileRepo.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        evaluateExecutionTime(start);
        return toDto(profile);
    }

    private BankAccountDto toDto(BankAccountProfile profile) {
        return new BankAccountDto(profile.getAccountNumber(),
                profile.getBalance(),
                profile.getCurrency(),
                profile.getStatus(),
                profile.getRiskScore());
    }

    public List<BankAccountDto> getAccountByAccNumMongoFilter(String status, int minRisk) {
        long start = System.nanoTime();
        var accounts = bankAccountProfileRepo.findByStatusAndRiskScoreGreaterThan(status, minRisk);

        evaluateExecutionTime(start);

        log.info("mongo filter status {}, minrisk {}, found {}", status, minRisk, accounts.size());

        return accounts.stream().map(this::toDto).toList();

    }
}
