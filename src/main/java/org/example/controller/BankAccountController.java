package org.example.controller;


import lombok.RequiredArgsConstructor;
import org.example.dto.BankAccountState;
import org.example.service.bank_account.BankAccountService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
public class BankAccountController {
    private final BankAccountService bankAccountService;

    @GetMapping("/clients-balance")
    public List<BankAccountState> getClientBalance() {
        return bankAccountService.findAll()
                .stream()
                .map(acc -> new BankAccountState(
                        acc.getAccountNumber(),
                        acc.getBalance()))
                .toList();
    }

    @GetMapping("/client/{accNum}")
    public BankAccountState getClientBalanceByAcc(@PathVariable String accNum) {
        var acc = bankAccountService.getAccount(accNum);
        return new BankAccountState(acc.getAccountNumber(), acc.getBalance());
    }


    @GetMapping("/caffeine/client/{accNum}")
    public BankAccountState getClientBalanceByAccCaffeine(@PathVariable String accNum) {
        return bankAccountService.getClientBalanceByAccCaffeine(accNum);

    }


    @PatchMapping("/caffeine/update/client/{accNum}")
    public BankAccountState updateClientBalanceByAccCaffeine(@PathVariable String accNum,
                                                             @RequestParam BigDecimal balance) {
        return bankAccountService.updateClientBalanceByAccCaffeine(accNum, balance.toBigInteger().doubleValue());
    }

    @GetMapping("/caffeine/client/rich/{accNum}")
    public BankAccountState getClientBalanceByAccCaffeineRich(@PathVariable String accNum) {
        return bankAccountService.getClientBalanceByAccCaffeineRich(accNum);

    }

    @GetMapping("/fallback/caffeine/client/{accNum}")
    public BankAccountState getClientBalanceByAccCaffeineFallback(@PathVariable String accNum) {
        return bankAccountService.getClientBalanceByAccCaffeineFallback(accNum);
    }


    @PatchMapping("/save-client-cahce-redis/{accNum}")
    public BankAccountState saveRedis(@PathVariable String accNum,
                                      @RequestParam BigDecimal balance) {
        return bankAccountService.saveRedis(accNum, balance.toBigInteger().doubleValue());
    }
}
