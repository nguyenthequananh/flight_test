package com.example.demo.service;

import com.example.demo.entity.Flight;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;

import java.time.Duration;

@Service
public class WebClientService {
    private final WebClient webClient = WebClient.create();

    public Flux<Flight> fetchFlights() {
        return webClient.get()
                .uri("http://localhost:8080/mock/flights/webflux")
                .retrieve()
                .bodyToFlux(Flight.class).delayElements(Duration.ofMillis(1000));
    }
}
