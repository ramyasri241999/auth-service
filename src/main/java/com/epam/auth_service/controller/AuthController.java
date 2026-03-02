package com.epam.auth_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.epam.auth_service.entity.User;
import com.epam.auth_service.repository.UserRepository;
import com.epam.auth_service.utility.JwtUtil;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	

	    private final AuthenticationManager authManager;
	    private final UserRepository repository;
	    private final PasswordEncoder encoder;

	    public AuthController(AuthenticationManager authManager,
	                          UserRepository repository,
	                          PasswordEncoder encoder) {
	        this.authManager = authManager;
	        this.repository = repository;
	        this.encoder = encoder;
	    }

	    @PostMapping("/register")
	    public ResponseEntity<?> register(@RequestBody User user) {

	        user.setPassword(encoder.encode(user.getPassword()));
	        repository.save(user);

	        return ResponseEntity.ok("User registered");
	    }

	    @PostMapping("/login")
	    public ResponseEntity<?> login(@RequestBody User request) {

	        Authentication authentication = authManager.authenticate(
	                new UsernamePasswordAuthenticationToken(
	                        request.getUsername(),
	                        request.getPassword()
	                )
	        );

	        String username = authentication.getName();
	        String token = JwtUtil.generateToken(username);

	        return ResponseEntity.ok(Map.of("token", token));
	    }
	
}