package com.example.presta.gateway.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

@RestController
public class GatewayController {

    private final RestTemplate rest = new RestTemplate();

    @GetMapping("/catalog/products")
    public Object proxyCatalog() {
        return rest.getForObject("http://localhost:8081/products", Object.class);
    }
}