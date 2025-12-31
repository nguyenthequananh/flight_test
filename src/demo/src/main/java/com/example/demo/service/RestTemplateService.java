package com.example.demo.service;

import com.example.demo.entity.Flight;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

@Service
public class RestTemplateService {
    private final RestTemplate restTemplate = new RestTemplate();

    public List<Flight> fetchFlights() {
        ResponseEntity<Flight[]> response =
                restTemplate.getForEntity(
                        "http://localhost:8080/mock/flights/rest",
                        Flight[].class
                );

        return Arrays.asList(response.getBody());
    }
}
