package com.assignment.userservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.assignment.userservice.entity.User;
import com.assignment.userservice.service.UserService;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;

@RestController
@RequestMapping("/user")
public class UserController {
	
	private final Counter totalRequests;
	private final Counter successCount;
	private final Counter failureCount;
	private final Timer latencyTimer;
	
	@Autowired
	private UserService service;
	
	public UserController(UserService service, MeterRegistry registry) {

	    this.service = service;

	    this.totalRequests = registry.counter("total_requests");
	    this.successCount = registry.counter("success_count");
	    this.failureCount = registry.counter("failure_count");
	    this.latencyTimer = registry.timer("request_latency_ms");
	}
	
	@PostMapping
	public User createUser(@RequestBody User user) {
		totalRequests.increment();
		return latencyTimer.record(()->{
			try {
				User saved=service.createUser(user);
				successCount.increment();
				return saved;
			}
			catch(Exception e) {
				failureCount.increment();
				throw e;
				}
		});		
	}
	
	@GetMapping("/{id}")
	public User getUser(@PathVariable String id) {
		totalRequests.increment();
		
		return latencyTimer.record(()->{
			try {
				User user=service.getUser(id);
				successCount.increment();
				return user;
			}
			catch(Exception e) {
				failureCount.increment();
				throw e;
			}
		});
				
	}

}
