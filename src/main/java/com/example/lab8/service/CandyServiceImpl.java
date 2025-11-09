package com.example.lab8.service;

import com.example.lab8.exception.ResourceNotFoundException;
import com.example.lab8.model.Candy;
import com.example.lab8.repository.CandyRepository;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;

@Service
public class CandyServiceImpl implements CandyService {

    private static final Logger log = LoggerFactory.getLogger(CandyServiceImpl.class);
    private final CandyRepository repository;

    public CandyServiceImpl(CandyRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Candy> getAll() {
        log.info("Getting all candies");
        return repository.findAll();
    }

    @Override
    public Candy getById(Long id) {
        try {
            log.info("Getting candy by id: {}", id);
            return repository.findById(id)
                    .orElseThrow(() -> new ResourceNotFoundException("Candy not found with id " + id));
        } catch (ResourceNotFoundException e) {
            log.error("Candy not found: {}", id, e);
            throw e; // можна пробросити далі
        } catch (Exception e) {
            log.error("Unexpected error while getting candy by id: {}", id, e);
            throw new RuntimeException("Something went wrong", e);
        }
    }

    @Override
    public Candy save(Candy candy) {
        log.info("Saving candy: {}", candy.getName());
        return repository.save(candy);
    }

    @Override
    public Candy update(Long id, Candy candy) {
        Candy existing = getById(id);
        existing.setName(candy.getName());
        existing.setPrice(candy.getPrice());
        existing.setAvailable(candy.getAvailable());
        log.info("Updating candy with id: {}", id);
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Candy candy = getById(id);
        log.info("Deleting candy with id: {}", id);
        repository.delete(candy);
    }

    // Приклад try-with-resources (optional)
    public void loadCandiesFromFile() {
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader("candies.csv"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                Candy candy = new Candy(parts[0], Double.parseDouble(parts[1]), Boolean.parseBoolean(parts[2]));
                repository.save(candy);
            }
        } catch (java.io.IOException e) {
            log.error("Error reading candies file", e);
        }
    }
}
