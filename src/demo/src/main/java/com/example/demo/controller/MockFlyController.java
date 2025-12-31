package com.example.demo.controller;

import com.example.demo.entity.Flight;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/mock/flights")
public class MockFlyController {


    @GetMapping("/rest")
    public List<Flight> getMockFlightsRest() {
        return List.of(
                new Flight(null, "VN004323453", "SGN", "HAN",
                        LocalDateTime.now().plusHours(2),
                        LocalDateTime.now().plusHours(4),
                        120.0),
                new Flight(null, "VN0034532", "SGN", "DAD",
                        LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(1).plusHours(1),
                        80.0)
        );
    }

    @GetMapping("/webflux")
    public Flux<Flight> getMockFlightsWebflux() {
        return Flux.just(
                new Flight(null, "WF00432", "SGN", "HAN",
                        LocalDateTime.now().plusHours(2),
                        LocalDateTime.now().plusHours(4),
                        129990.0),
                new Flight(null, "WF34300432", "SGN", "DAD",
                        LocalDateTime.now().plusDays(1),
                        LocalDateTime.now().plusDays(1).plusHours(1),
                        99999.0)
        );
    }
}
