package org.example.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "bank_accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BankAccount {
    public static final String ACCOUNT_NUMBER = "accountNumber";

    @Id
    @Column(name = ACCOUNT_NUMBER, length = 20)
    private String accountNumber;

    @Column(name = "balance", nullable = false)
    private double balance;

    @OneToOne(mappedBy = "bankAccount", fetch = FetchType.LAZY)
    private AccountInfo accountInfo;

    @OneToOne(mappedBy = "bankAccount", fetch = FetchType.LAZY)
    private AccountRisk accountRisk;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }


    @Override
    public String toString() {
        return "BankAccount{" +
                "accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                '}';
    }
}