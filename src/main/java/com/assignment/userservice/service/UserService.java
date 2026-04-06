package com.assignment.userservice.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.assignment.userservice.entity.User;
import com.assignment.userservice.repository.UserRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    // ✅ CREATE USER (Idempotency + Retry + Circuit Breaker)
    @Retryable(
            value = Exception.class,
            maxAttempts = 3,
            backoff = @Backoff(delay = 2000, multiplier = 2, random = true)
    )
    @CircuitBreaker(
            name = "userService",
            fallbackMethod = "fallbackCreateUser"
    )
    public User createUser(User user) {

        // ✅ Idempotency check
        Optional<User> existing = repository.findById(user.getUserId());
        if (existing.isPresent()) {
            return existing.get();
        }

        // ✅ Set created time
        user.setCreatedAt(LocalDateTime.now());

        return repository.save(user);
    }

    // ✅ GET USER (Proper error handling + Circuit Breaker)
    @CircuitBreaker(
            name = "userService",
            fallbackMethod = "fallbackGetUser"
            
    )
    public User getUser(String id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    // ✅ FALLBACK FOR CREATE (System failure only)
    public User fallbackCreateUser(User user, Exception ex) {

        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "User service temporarily unavailable. Please try again later."
        );
    }

    // ✅ FALLBACK FOR GET (System failure only)
    public User fallbackGetUser(String id, Exception ex) {

        throw new ResponseStatusException(
                HttpStatus.SERVICE_UNAVAILABLE,
                "User service temporarily unavailable. Please try again later."
        );
    }
}
