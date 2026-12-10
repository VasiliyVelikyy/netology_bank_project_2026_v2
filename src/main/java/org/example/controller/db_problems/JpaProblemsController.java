package org.example.controller.db_problems;


import lombok.RequiredArgsConstructor;
import org.example.dto.BankAccountDto;
import org.example.service.db_problem.JpaProblemsService;
import org.example.service.db_problem.MongoProfileService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jpa/problems")
@RequiredArgsConstructor
public class JpaProblemsController {
    private final JpaProblemsService jpaProblemsService;
    private final MongoProfileService mongoProfileService;

    @GetMapping("/account-bad")
    public List<BankAccountDto> getAccountWithNPlusOne() {
        return jpaProblemsService.getAccountWithNPlusOne();
    }

    @GetMapping("/account-good")
    public List<BankAccountDto> getAccountWithoutNPlusOne() {
        return jpaProblemsService.getAccountWithoutNPlusOne();
    }

//    @GetMapping("/db/profile/{accountNumber}")
//    public BankAccountDto getAccountByAccNum(@PathVariable String accountNumber){
//        return mongoProfileService.getAccountByAccNum(accountNumber);
//    }

    @GetMapping("/h2/profile/filter")
    public List<BankAccountDto> getAccountByAccNumFilter(@RequestParam String status,
                                                         @RequestParam int minRisk) {
        return jpaProblemsService.getAccountByAccNumFilter(status, minRisk);
    }

    @GetMapping("/mongo/profile/filter")
    public List<BankAccountDto> getAccountByAccNumMongoFilter(@RequestParam String status,
                                                              @RequestParam int minRisk) {
        return mongoProfileService.getAccountByAccNumMongoFilter(status, minRisk);
    }

    @GetMapping("/account-pagination")
    public Page<BankAccountDto> getAccountPaginated(@RequestParam(defaultValue = "0") int page,
                                                    @RequestParam(defaultValue = "20") int size,
                                                    @RequestParam(required = false) String sort,
                                                    @RequestParam(required = false) String direction) {
        return jpaProblemsService.getAccountPaginated(page, size, sort, direction);
    }

}
