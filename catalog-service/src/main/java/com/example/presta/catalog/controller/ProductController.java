package com.example.presta.catalog.controller;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final Map<UUID, Product> db = new ConcurrentHashMap<>();

    @GetMapping
    public Collection<Product> list() { return db.values(); }

    @PostMapping
    public Product create(@RequestBody Product p) {
        UUID id = UUID.randomUUID();
        p.setId(id);
        db.put(id, p);
        return p;
    }
}

class Product {
    private UUID id;
    private String nombre;
    private Double precio;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
}