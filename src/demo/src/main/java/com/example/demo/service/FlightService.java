package com.example.demo.service;

import com.example.demo.entity.Flight;
import com.example.demo.repository.FlightRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FlightService {
    private final FlightRepository flightRepository;
    private final RestTemplateService restTemplateService;
    private final WebClientService webClientService;

    public List<Flight> search(LocalDate from, LocalDate to) {
        if (from != null && to != null && from.isAfter(to)) {
            throw new IllegalArgumentException("from must be before or equal to to");
        }
        List<Flight> flights = restTemplateService.fetchFlights();

        if (from != null) {
            flights = flights.stream().filter(f ->
                    !f.getDepartureTime().toLocalDate().isBefore(from)
            ).collect(Collectors.toList());
        }

        if (to != null) {
            flights = flights.stream().filter(f ->
                    !f.getDepartureTime().toLocalDate().isAfter(to)
            ).collect(Collectors.toList());
        }
        flightRepository.saveAll(flights);

        return flights;
    }
    public Flux<Flight> searchWebClient(LocalDate from, LocalDate to) {
        if (from != null && to != null && from.isAfter(to)) {
            return webClientService.fetchFlights();
        }

        return webClientService.fetchFlights()
                .filter(f -> from == null || !f.getDepartureTime().toLocalDate().isBefore(from))
                .filter(f -> to == null || !f.getDepartureTime().toLocalDate().isAfter(to))
                .collectList()
                .flatMapMany(filtered ->
                        Mono.fromCallable(() -> flightRepository.saveAll(filtered))
                                .subscribeOn(Schedulers.boundedElastic())
                                .flatMapMany(Flux::fromIterable)
                ).delayElements(Duration.ofMillis(1000));
    }
}
