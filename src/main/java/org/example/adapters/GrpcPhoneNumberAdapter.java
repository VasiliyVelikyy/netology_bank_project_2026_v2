package org.example.adapters;

import lombok.RequiredArgsConstructor;
import org.example.integration.PhoneNumberGrpcClient;
import org.example.ports.PhoneNumberPort;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component("grpcPhoneAdapter")
@RequiredArgsConstructor
public class GrpcPhoneNumberAdapter implements PhoneNumberPort {
    private final PhoneNumberGrpcClient phoneNumberGrpcClient;

    @Override
    public CompletableFuture<String> getPhoneNumberAsync(String accountNumber) {
        return phoneNumberGrpcClient.getPhoneNumberAsync(accountNumber);
    }
}
