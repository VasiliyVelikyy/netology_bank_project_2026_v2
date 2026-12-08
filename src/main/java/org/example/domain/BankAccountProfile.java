package org.example.domain;


import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "bank_account_profiles")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@CompoundIndex(name = "status_risk_idx", def = "{'status': 1, 'riskScore': 1}")
public class BankAccountProfile {

    @Id
    private String id;

    @Indexed(unique = true)
    private String accountNumber;

    private double balance;
    private String currency;
    private String status;
    private LocalDateTime cratedAt;
    private LocalDateTime lastTransactionAt;
    private Integer riskScore;
    private LocalDateTime lastCredit;


}
