package br.com.fiap.skycare.controller;

import br.com.fiap.skycare.dto.auth.LoginRequest;
import br.com.fiap.skycare.dto.auth.LoginResponse;
import br.com.fiap.skycare.dto.auth.RegisterRequest;
import br.com.fiap.skycare.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService service;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest request) {
        return ResponseEntity.ok(service.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody @Valid RegisterRequest request) {
        service.registrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
