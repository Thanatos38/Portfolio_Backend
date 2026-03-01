package com.Khushal.portfolio.cms.controller;


import com.Khushal.portfolio.cms.repository.UserRepository;
import com.Khushal.portfolio.cms.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");

        var user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid email"));

        if(!BCrypt.checkpw(password, user.getPasswordHash())){
            throw new RuntimeException("Invalid password");
        }
        String token = jwtUtil.generateToken(email);

        return Map.of("token", token);
    }
}
