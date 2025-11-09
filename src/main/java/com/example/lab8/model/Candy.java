package com.example.lab8.model;

import jakarta.persistence.*;

@Entity
public class Candy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private Double price;
    private Boolean available;

    public Candy() {}

    public Candy(String name, Double price, Boolean available) {
        this.name = name;
        this.price = price;
        this.available = available;
    }

    // Гетери і сетери
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Boolean getAvailable() { return available; }
    public void setAvailable(Boolean available) { this.available = available; }

    // Вкладений клас категорії 
    @Embeddable
    public static class Category {
        private String name;
        public Category() {}
        public Category(String name) { this.name = name; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }
}
