package org.example.dto;

public record DepositRequest(String accountNumber,
                             double amount) {
}
