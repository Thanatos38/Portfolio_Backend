package com.Khushal.portfolio.cms.controller;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dev")
public class DevController {

    @GetMapping("/hash")
    public String hash(@RequestParam String password) {
        return new BCryptPasswordEncoder().encode(password);
    }
}
