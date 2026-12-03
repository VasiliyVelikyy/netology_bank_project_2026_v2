package org.example.controller.cqrs;


import lombok.RequiredArgsConstructor;
import org.example.dto.ClientBalanceAndPhoneInfo;
import org.example.service.cqrs.ClientQueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Чтение
 */
@RestController
@RequestMapping("/cqrs/queries")
@RequiredArgsConstructor
public class ClientQueryController {
    private final ClientQueryService clientQueryService;

    @GetMapping("/client/{accountNumber}")
    public ResponseEntity<ClientBalanceAndPhoneInfo> getClientInfo(@PathVariable String accountNumber){
        var info = clientQueryService.getClientInfo(accountNumber);
        return ResponseEntity.ok(info);
    }

}
