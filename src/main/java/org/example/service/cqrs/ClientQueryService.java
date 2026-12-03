package org.example.service.cqrs;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dto.ClientBalanceAndPhoneInfo;
import org.example.repo.ClientViewRepository;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClientQueryService {
    private final ClientViewRepository clientViewRepository;

    public ClientBalanceAndPhoneInfo getClientInfo(String accountNumber) {
        log.debug("Запрос информации о клиенте {}", accountNumber);

        var view = clientViewRepository.findById(accountNumber)
                .orElseThrow(() -> {
                    log.warn("Read model не найдена для счета {}", accountNumber);
                    return new NoSuchElementException("Данные по клиенту не найдены: " + accountNumber);
                });

        return new ClientBalanceAndPhoneInfo(view.getAccountNumber(),
                view.getBalance(),
                view.getPhoneNumber());
    }
}
