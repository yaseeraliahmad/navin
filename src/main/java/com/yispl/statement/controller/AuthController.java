package com.yispl.statement.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class AuthController {
    @PostMapping("/auth")
    public String authenticate(@RequestParam String username, @RequestParam String password) {
        if("user".equals(username.toLowerCase()) && "password".equals(password.toLowerCase())) {
            return "Authentication successful";
        } else {
            return "Authentication failed";
        }
    }
    
}
