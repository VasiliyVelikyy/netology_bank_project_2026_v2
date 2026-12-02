package org.example;


import lombok.extern.slf4j.Slf4j;
import netology_bank_project_2026.grpc.PhoneServiceGrpc;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.grpc.client.ImportGrpcClients;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@Slf4j
@EnableScheduling
@ImportGrpcClients(target = "phone-service", types = PhoneServiceGrpc.PhoneServiceFutureStub.class)
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

}