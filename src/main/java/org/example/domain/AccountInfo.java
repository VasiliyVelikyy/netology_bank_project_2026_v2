package org.example.domain;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

import static org.example.domain.BankAccount.ACCOUNT_NUMBER;

@Entity
@Table(name = "account_info")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountInfo {

    @Id
    @Column(name = ACCOUNT_NUMBER, length = 20)
    private String accountNumber;

    @Column(name = "currency", length = 3, nullable = false)
    private String currency;

    @Column(name = "status", length = 20, nullable = false)
    private String status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "last_transaction_at")
    private LocalDateTime lastTransactionAt;

    @OneToOne
    @MapsId
    @JoinColumn(name = ACCOUNT_NUMBER)
    private BankAccount bankAccount;
}
