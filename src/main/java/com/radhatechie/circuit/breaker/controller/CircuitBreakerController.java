package com.radhatechie.circuit.breaker.controller;

import com.radhatechie.circuit.breaker.service.ExternalService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CircuitBreakerController {

    private final ExternalService externalService;

    public CircuitBreakerController(ExternalService externalService) {
        this.externalService = externalService;
    }

    @GetMapping("/test")
    public String testCircuitBreaker() {
        return externalService.callExternalService();
    }
}
