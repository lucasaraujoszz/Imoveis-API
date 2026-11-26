package com.kauan.imoveis_api.infrastructure.web.controller;

import com.kauan.imoveis_api.application.port.in.LoginUseCase;
import com.kauan.imoveis_api.infrastructure.web.dto.LoginRequest;
import com.kauan.imoveis_api.infrastructure.web.dto.LoginResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final LoginUseCase loginUseCase;

        @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        LoginResponse response = loginUseCase.executar(request);
        return ResponseEntity.ok(response);
    }
}