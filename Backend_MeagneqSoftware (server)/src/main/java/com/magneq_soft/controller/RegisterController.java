package com.magneq_soft.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.magneq_soft.model.Users;
import com.magneq_soft.repository.UserRepository;

@RestController
@RequestMapping("/api")
public class RegisterController {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestParam String role,
                                      @RequestParam String username,
                                      @RequestParam String phone_number,
                                      @RequestParam String email,
                                      @RequestParam String password,
                                      @RequestParam String city,
                                      @RequestParam String state) {

        if (role.isEmpty() || username.isEmpty() || phone_number.isEmpty() ||
                email.isEmpty() || password.isEmpty() || city.isEmpty() || state.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "message", "All fields are required"
            ));
        }

        // Check duplicate
        if (userRepository.existsByEmailOrPhoneNumber(email, phone_number)) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", "error",
                    "message", "Email or Phone Number already registered"
            ));
        }

        // Generate User ID (Like your MG + random)
        String userId = "MG" + System.currentTimeMillis() + (int) (Math.random() * 9000 + 1000);

        Users user = new Users();
        user.setUserId(userId);
        user.setRole(role);
        user.setUsername(username);
        user.setPhoneNumber(phone_number);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password)); // encrypt
        user.setCity(city);
        user.setState(state);

        userRepository.save(user);

        return ResponseEntity.ok(Map.of(
                "status", "success",
                "message", "Registration successful",
                "user_id", userId
        ));
    }
}
