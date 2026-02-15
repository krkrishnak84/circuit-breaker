package com.radhatechie.circuit.breaker.controller;

import com.radhatechie.circuit.breaker.service.ExternalApiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    private final ExternalApiService service;

    public TestController(ExternalApiService service) {
        this.service = service;
    }

    @GetMapping("/call")
    public String callService() {
        return service.callExternalApi();
    }
}
