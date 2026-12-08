package org.example.domain;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "account_info")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AccountInfo {

    @Id
    @Column(length = 20)
    private String accountNumber;

    @Column(length = 3, nullable = false)
    private String currency;

    @Column(length = 20, nullable = false)
    private String status;

    @Column
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime lastTransactionAt;

    @OneToOne
    @MapsId
    @JoinColumn(name = "account_number")
    private BankAccount bankAccount;
}
