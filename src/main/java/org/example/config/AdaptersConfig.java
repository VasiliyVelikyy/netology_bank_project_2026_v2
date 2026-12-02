package org.example.config;


import org.example.adapters.GrpcPhoneNumberAdapter;
import org.example.adapters.WebClientPhoneNumberAdapter;
import org.example.ports.AccountRepositoryPort;
import org.example.service.core.ClientAggregationCoreService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@Configuration
public class AdaptersConfig {

    @Bean("grpcAggregationSerice")
    public ClientAggregationCoreService grpcAggregationService(
            AccountRepositoryPort accountRepositoryPort,
            GrpcPhoneNumberAdapter grpcPhoneNumberAdapter,
            Executor asyncExecutor) {

        return new ClientAggregationCoreService(
                accountRepositoryPort,
                grpcPhoneNumberAdapter,
                asyncExecutor);

    }

    @Bean("restAggregationSerice")
    public ClientAggregationCoreService restAggregationService(
            AccountRepositoryPort accountRepositoryPort,
            WebClientPhoneNumberAdapter webClientPhoneNumberAdapter,
            Executor asyncExecutor) {

        return new ClientAggregationCoreService(
                accountRepositoryPort,
                webClientPhoneNumberAdapter,
                asyncExecutor);
    }


    @Bean
    public Executor asyncExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(10);
        executor.setMaxPoolSize(20);
        executor.setThreadNamePrefix("aggr-");
        executor.initialize();
        return executor;
    }
}
