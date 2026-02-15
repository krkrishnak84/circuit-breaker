package com.radhatechie.circuit.breaker.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ExternalService {

    private final RestTemplate restTemplate = new RestTemplate();

    @CircuitBreaker(name = "sampleService", fallbackMethod = "fallbackResponse")
    public String callExternalService() {
        // Simulate failure or call a real endpoint
        String url = "http://httpstat.us/503"; // Returns 503 error
        return restTemplate.getForObject(url, String.class);
    }

    public String fallbackResponse(Exception ex) {
        return "Service is temporarily unavailable. Please try again later.";
    }
}
