package com.example.demo.controller;

import com.example.demo.entity.Flight;
import com.example.demo.service.FlightService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.time.LocalDate;
import java.util.List;
@Slf4j
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/flights")
@RequiredArgsConstructor
public class FlightController {

    private final FlightService flightService;

    @GetMapping("/search-restemplate")
    public List<Flight> search(
            @RequestParam(required = false, name = "from") LocalDate from,
            @RequestParam(required = false, name = "to") LocalDate to) {
        log.info("Received search-restemplate request with from: {} and to: {}", from, to);
        return flightService.search(from, to);
    }
    @GetMapping("/search-webclient")
    public Flux<Flight> searchWebClient(
            @RequestParam(required = false, name = "from") LocalDate from,
            @RequestParam(required = false, name = "to") LocalDate to) {
        log.info("Received search-webclient request with from: {} and to: {}", from, to);
        return flightService.searchWebClient(from, to);
    }
}