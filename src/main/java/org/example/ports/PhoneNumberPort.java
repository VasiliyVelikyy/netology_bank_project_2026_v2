package org.example.ports;

import java.util.concurrent.CompletableFuture;

public interface PhoneNumberPort {
    CompletableFuture<String> getPhoneNumberAsync(String accountNumber);
}
