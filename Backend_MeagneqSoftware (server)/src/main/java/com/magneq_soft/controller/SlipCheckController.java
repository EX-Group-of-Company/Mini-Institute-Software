package com.magneq_soft.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

import com.magneq_soft.repository.UserRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SlipCheckController {

    private final UserRepository userRepository;

    public SlipCheckController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/check-slip")
    public ResponseEntity<Map<String, String>> checkSlip(
            @RequestParam("user_id") String userId,
            @RequestParam("slipno") String slipno) {

        boolean exists = userRepository.existsByUserIdAndSlipno(userId, slipno);

        Map<String, String> response = new HashMap<>();
        if (exists) {
            response.put("status", "success");
            response.put("message", "SlipNo Matched");
        } else {
            response.put("status", "error");
            response.put("message", "SlipNo Not Matched");
        }

        return ResponseEntity.ok(response);
    }
}
