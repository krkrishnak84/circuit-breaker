package com.radhatechie.circuit.breaker.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.circuitbreaker.resilience4j.Resilience4JCircuitBreakerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ExternalApiService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final Resilience4JCircuitBreakerFactory circuitBreakerFactory;

    @Autowired
    public ExternalApiService(Resilience4JCircuitBreakerFactory circuitBreakerFactory) {
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    public String callExternalApi() {
        return circuitBreakerFactory.create("myCircuitBreaker")
            .run(() -> restTemplate.getForObject("https://httpstat.us/503", String.class),
                 throwable -> fallbackResponse());
    }

    public String fallbackResponse() {
        return "Fallback: Service is currently unavailable.";
    }
}
