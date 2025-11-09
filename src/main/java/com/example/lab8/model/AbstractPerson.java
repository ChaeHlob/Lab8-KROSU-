package com.example.lab8.model;


 // Базовий абстрактний клас для осіб .

public abstract class AbstractPerson {
    protected String name;
    protected String email;

    public AbstractPerson() {
    }

    public AbstractPerson(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public abstract String getRole();
}
