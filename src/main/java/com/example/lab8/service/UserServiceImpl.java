package com.example.lab8.service;

import com.example.lab8.model.User;
import com.example.lab8.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
    private final UserRepository repository;

    public UserServiceImpl(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<User> getAll() {
        log.info("Getting all users");
        return repository.findAll();
    }

    @Override
    public User getById(Long id) {
        try {
            log.info("Getting user by id: {}", id);
            return repository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found with id " + id));
        } catch (RuntimeException e) {
            log.error("Error getting user with id: {}", id, e);
            throw e;
        }
    }

    @Override
    public User create(User user) {
        log.info("Creating user: {}", user.getName());
        try {
            return repository.save(user);
        } catch (Exception e) {
            log.error("Error creating user: {}", user.getName(), e);
            throw new RuntimeException("Failed to create user", e);
        }
    }

    @Override
    public User update(Long id, User user) {
        log.info("Updating user with id: {}", id);
        try {
            User existing = getById(id);
            existing.setName(user.getName());
            existing.setEmail(user.getEmail());
            return repository.save(existing);
        } catch (Exception e) {
            log.error("Error updating user with id: {}", id, e);
            throw new RuntimeException("Failed to update user", e);
        }
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting user with id: {}", id);
        try {
            User user = getById(id);
            repository.delete(user);
        } catch (Exception e) {
            log.error("Error deleting user with id: {}", id, e);
            throw new RuntimeException("Failed to delete user", e);
        }
    }
}
