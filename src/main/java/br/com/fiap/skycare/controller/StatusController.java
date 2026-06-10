package br.com.fiap.skycare.controller;

import java.time.LocalDateTime;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatusController {
    @GetMapping("/status")
    public Map<String, Object> status() {
        return Map.of("api", "SkyCare API", "status", "online", "dataHora", LocalDateTime.now());
    }
}
