package org.example.controller;


import org.example.dto.ClientBalanceAndPhoneInfo;
import org.example.service.core.ClientAggregationCoreService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HexagonalArchDemonstrateController {
    private final ClientAggregationCoreService restService;
    private final ClientAggregationCoreService grpcService;

    public HexagonalArchDemonstrateController(
            @Qualifier("restAggregationService") ClientAggregationCoreService restService,
            @Qualifier("grpcAggregationService") ClientAggregationCoreService grpcService) {
        this.restService = restService;
        this.grpcService = grpcService;
    }

    @GetMapping("/aggregate/rest")
    public List<ClientBalanceAndPhoneInfo> aggregateByRest() {
        return restService.getFullClientInfo();
    }


    @GetMapping("/aggregate/grpc")
    public List<ClientBalanceAndPhoneInfo> aggregateByGrpc() {
        return grpcService.getFullClientInfo();
    }
}
