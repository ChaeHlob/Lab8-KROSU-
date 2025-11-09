package com.example.lab8.service;

import com.example.lab8.model.Candy;
import java.util.List;

public interface CandyService {
    List<Candy> getAll();
    Candy getById(Long id);
    Candy save(Candy candy);
    Candy update(Long id, Candy candy);
    void delete(Long id);
}
