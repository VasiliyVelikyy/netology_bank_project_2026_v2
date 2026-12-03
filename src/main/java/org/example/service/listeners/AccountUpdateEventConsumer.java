package org.example.service.listeners;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.domain.ClientView;
import org.example.dto.AccountUpdateEvent;
import org.example.repo.ClientViewRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountUpdateEventConsumer {
    private final ClientViewRepository clientViewRepository;
    private final ObjectMapper objectMapper;


    @KafkaListener(topics = "${account.deposit.topic}", groupId = "cqrs-read-model-updater")
    public void handleAccountUpdated(String eventJson) {
        handle(eventJson);
    }

    private void handle(String eventJson) {
        try {
            log.info("Получено событие из кафки {}", eventJson);
            var event = objectMapper.readValue(eventJson, AccountUpdateEvent.class);

            var view = clientViewRepository.findById(event.accountNumber())
                    .orElseGet(() -> {
                        log.warn("Read model не найден для счета {}, создаем новую модель");
                        return new ClientView();
                    });

            setParams(event,view);

            clientViewRepository.save(view);
            log.info("Read model обновлен для счета {} баланс {}", event.accountNumber(),
                    event.balance());
        } catch (JacksonException ex) {
            log.error("Ошибка сериализации из кафки {}", ex.getMessage());
        } catch (Exception e) {
            log.error("Не известная ошибка {}", e.getMessage());
        }
    }

    private void setParams(AccountUpdateEvent event, ClientView view) {
        view.setAccountNumber(event.accountNumber());
        view.setBalance(event.balance());
        view.setLastUpdate(event.timeStamp());
    }
}
