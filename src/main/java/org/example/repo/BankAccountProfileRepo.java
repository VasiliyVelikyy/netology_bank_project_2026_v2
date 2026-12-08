package org.example.repo;

import org.example.domain.BankAccountProfile;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface BankAccountProfileRepo extends MongoRepository<BankAccountProfile, String> {
    Optional<BankAccountProfile> findByAccountNumber(String accountNumber);

    List<BankAccountProfile> findByStatusAndRiskScoreGreaterThan(String status, Integer riskScoreIsGreaterThan);
}
