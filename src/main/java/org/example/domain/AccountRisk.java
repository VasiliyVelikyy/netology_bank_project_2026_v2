package org.example.domain;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

import static org.example.domain.BankAccount.ACCOUNT_NUMBER;

@Entity
@Table(name = "account_risk")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountRisk {
    @Id
    @Column(name = ACCOUNT_NUMBER, length = 20)
    private String accountNumber;

    @Column(name = "risk_score")
    private Integer riskScore;

    @Column(name = "last_credit")
    private LocalDateTime lastCredit;

    @OneToOne
    @MapsId
    @JoinColumn(name = ACCOUNT_NUMBER, referencedColumnName = ACCOUNT_NUMBER)
    private BankAccount bankAccount;

}

