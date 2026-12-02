package org.example.adapters;


import lombok.RequiredArgsConstructor;
import org.example.integration.PhoneWebClient;
import org.example.ports.PhoneNumberPort;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component("webPhoneAdapter")
@RequiredArgsConstructor
public class WebClientPhoneNumberAdapter implements PhoneNumberPort {
    private final PhoneWebClient webClient;

    @Override
    public CompletableFuture<String> getPhoneNumberAsync(String accountNumber) {
        return webClient.getPhoneNumberAsync(accountNumber);
    }
}
