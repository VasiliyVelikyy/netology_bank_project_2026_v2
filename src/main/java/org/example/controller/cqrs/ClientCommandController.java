package org.example.controller.cqrs;


import lombok.RequiredArgsConstructor;
import org.example.dto.DepositRequest;
import org.example.service.cqrs.ClientCommandService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Запись
 */
@RestController
@RequestMapping("/cqrs/commands")
@RequiredArgsConstructor
public class ClientCommandController {
    private final ClientCommandService clientCommandService;


    @PostMapping("/deposit")
    public ResponseEntity<Void> deposit(@RequestBody DepositRequest depositRequest){
        clientCommandService.deposite(depositRequest);
        return ResponseEntity.accepted().build();
    }
}
