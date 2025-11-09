package com.example.lab8.controller;

import com.example.lab8.model.Candy;
import com.example.lab8.service.CandyService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/candies")
public class CandyController {

    private final CandyService service;

    public CandyController(CandyService service) {
        this.service = service;
    }

    @GetMapping
    public List<Candy> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Candy getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Candy create(@RequestBody Candy candy) {
        return service.save(candy);
    }

    @PutMapping("/{id}")
    public Candy update(@PathVariable Long id, @RequestBody Candy candy) {
        return service.update(id, candy);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
