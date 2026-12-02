package org.example.service.core;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.ClientBalanceAndPhoneInfo;
import org.example.ports.AccountRepositoryPort;
import org.example.ports.PhoneNumberPort;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

import static org.example.util.TimeUtil.evaluateExecutionTime;

@Slf4j
@RequiredArgsConstructor
public class ClientAggregationCoreService {
    public static final int TIMEOUT = 1;
    private final AccountRepositoryPort accountRepositoryPort;
    private final PhoneNumberPort phoneNumberPort;
    private final Executor asyncExecutor;

    public List<ClientBalanceAndPhoneInfo> getFullClientInfo() {
        long startTime = System.nanoTime();
        var accounts = accountRepositoryPort.findAllAccount();

        var futures = accounts.stream()
                .map(acc -> phoneNumberPort.getPhoneNumberAsync(acc.getAccountNumber())
                        .orTimeout(TIMEOUT, TimeUnit.SECONDS)
                        .exceptionally(ex -> {
                            log.warn("Сбой {}, {}", acc.getAccountNumber(), ex.getMessage());
                            return "TIMEOUT";
                        })
                        .thenApplyAsync(phone -> new ClientBalanceAndPhoneInfo(acc.getAccountNumber(),
                                        acc.getBalance(), phone),
                                asyncExecutor)
                ).toList();

        var results = futures.stream()
                .map(CompletableFuture::join)
                .toList();

        evaluateExecutionTime(startTime);
        return results;

    }
}
