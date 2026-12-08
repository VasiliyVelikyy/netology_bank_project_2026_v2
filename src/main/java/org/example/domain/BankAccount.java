package org.example.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.GetMapping;

@Entity
@Table(name = "bank_accounts")
@Getter
@Setter
@AllArgsConstructor
public class BankAccount {
    @Id
    @Column(name = "account_number", length = 20)
    private String accountNumber;

    @Column(name = "balance", nullable = false)
    private double balance;

    @OneToOne(mappedBy = "bankAccount", fetch = FetchType.LAZY)
    private AccountInfo accountInfo;

    @OneToOne(mappedBy = "bankAccount", fetch = FetchType.LAZY)
    private AccountRisk accountRisk;

    public BankAccount() {
    }

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }


}
