package com.example.blog.management.system.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.blog.management.system.Responsitory.UserRepository;
import com.example.blog.management.system.login.LoginRequest;
import com.example.blog.management.system.user.User;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/users")
public class UserController {
		
@Autowired
	    private UserRepository userRepository;

	    // ✅ Get all users
	    @GetMapping
	    public List<User> getAllUsers() {
	        return userRepository.findAll();
	    }

	    // ✅ Get a single user by ID
	    @GetMapping("/{id}")
	    public Optional<User> getUserById(@PathVariable Long id) {
	        return userRepository.findById(id);
	    }

	    // ✅ Add a new user
	    @PostMapping("/createUser")
	    public User createUser(@RequestBody User user) {
	        return userRepository.save(user);
	    }
	    
	    @PostMapping("/login")
	    public Object login(@RequestBody LoginRequest loginRequest) {
	        User user = userRepository.findByEmail(loginRequest.getEmail())
	                .orElse(null);

	        if (user == null) {
	        	throw new RuntimeException("❌ User not found!");
	        }

	        if (!user.getPassword().equals(loginRequest.getPassword())) {
	            return "⚠️ Incorrect password!";
	        }

	        return "✅ Login successful! Welcome ";
	    }
	
	}
