package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class CustomController {

    @GetMapping("/api/status")
    public Map<String, String> getStatus() {
        return Map.of("status", "System is up", "version", "Spring Boot 4.0.6");
    }
}
