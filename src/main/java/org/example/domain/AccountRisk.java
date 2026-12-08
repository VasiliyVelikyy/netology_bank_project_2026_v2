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
@AllArgsConstructor
@NoArgsConstructor
public class AccountRisk {
    @Id
    @Column(length = 20)
    private String accountNumber;

    @Column
    private Integer riskScore;

    @Column
    private LocalDateTime lastCredit;

    @OneToOne
    @MapsId
    @JoinColumn(name = "account_number")
    private BankAccount bankAccount;

}
