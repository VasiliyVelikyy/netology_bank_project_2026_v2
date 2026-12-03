package org.example.service.cqrs;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.AccountUpdateEvent;
import org.example.dto.DepositRequest;
import org.example.service.bank_account.BankAccountService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClientCommandService {
    private final BankAccountService bankAccountService;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${account.deposit.topic}")
    private String accountDepositTopic;

    @Transactional
    public void deposite(DepositRequest depositRequest) {
        log.debug("Обработка команды deposit для счета {}", depositRequest.accountNumber());

        var acc = bankAccountService.findByAccNumForUpdate(depositRequest.accountNumber());
        acc.setBalance(acc.getBalance() + depositRequest.amount());
        bankAccountService.save(acc);

        var event = new AccountUpdateEvent(depositRequest.accountNumber(),
                acc.getBalance(),
                Instant.now());

        kafkaTemplate.send(accountDepositTopic, acc.getAccountNumber(), event);

        log.info("Событие accountUpdateEvent отправлено в  кафку для счета {} ,баланс {}",
                event.accountNumber(),
                event.balance());
    }
}
