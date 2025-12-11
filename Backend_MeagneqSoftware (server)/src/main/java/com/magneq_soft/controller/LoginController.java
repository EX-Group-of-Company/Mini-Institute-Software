package com.magneq_soft.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.magneq_soft.jwt.JwtUtil;
import com.magneq_soft.model.Users;
import com.magneq_soft.repository.UserRepository;

@RestController
@RequestMapping("/api")
public class LoginController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtil jwtUtil;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestParam String email,
            @RequestParam String password) {

        if (email == null || password == null ||
                email.isBlank() || password.isBlank()) {
            return ResponseEntity.badRequest()
                    .body(Map.of("status", "failed", "message", "All fields required"));
        }

        Users user = userRepository.findByEmail(email);

        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
            return ResponseEntity.status(401)
                    .body(Map.of("status", "failed", "message", "Invalid credentials"));
        }

        // ✅ Fix : Converting user_id Long to match JWT util signature
        String token = jwtUtil.generateToken(user.getUserId(), user.getRole());

        return ResponseEntity.ok(Map.of(
                "status", "success",
                "message", "Login successful",
                "token", token,
                "user_id", user.getUserId(),
                "role", user.getRole()
        ));
    }
}
