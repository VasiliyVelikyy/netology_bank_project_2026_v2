package org.example.domain;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "account_risk")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountRisk {
    @Id
    @Column(name = "account_number", length = 20)
    private String accountNumber;

    @Column(name = "risk_score")
    private Integer riskScore;

    @Column(name = "last_credit")
    private LocalDateTime lastCredit;

    @OneToOne
    @MapsId
    @JoinColumn(name = "account_number", referencedColumnName = "account_number")
    private BankAccount bankAccount;

}

