package org.example.integration;

import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import netology_bank_project_2026.grpc.PhoneRequest;
import netology_bank_project_2026.grpc.PhoneResponse;
import netology_bank_project_2026.grpc.PhoneServiceGrpc;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Component
@Slf4j
@RequiredArgsConstructor
public class PhoneNumberGrpcClient {
    private final PhoneServiceGrpc.PhoneServiceFutureStub phoneServiceStub;

    public CompletableFuture<String> getPhoneNumberAsync(String accountNumber) {
        log.info("grpc: запрос телефона для счета {}", accountNumber);

        var request = PhoneRequest.newBuilder()
                .setAccountNumber(accountNumber)
                .build();

        CompletableFuture<String> resultFuture = new CompletableFuture<>();

        ListenableFuture<PhoneResponse> grpcFuture = phoneServiceStub.getPhoneNumber(request);


        Futures.addCallback(grpcFuture,
                createCallback(resultFuture),
                MoreExecutors.directExecutor());

        return resultFuture;
    }


    private static @NonNull FutureCallback<PhoneResponse> createCallback(CompletableFuture<String> resultFuture) {
        return new FutureCallback<>() {
            @Override
            public void onSuccess(PhoneResponse response) {
                resultFuture.complete(response.getPhoneNumber());
            }

            @Override
            public void onFailure(Throwable t) {
                log.error("grpc error {}", t.getMessage());
                resultFuture.completeExceptionally(t);
            }
        };
    }
}
