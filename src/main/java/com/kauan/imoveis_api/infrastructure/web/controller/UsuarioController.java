package com.kauan.imoveis_api.infrastructure.web.controller;

import com.kauan.imoveis_api.application.port.in.CadastrarUsuarioUseCase;
import com.kauan.imoveis_api.domain.model.Usuario;
import com.kauan.imoveis_api.infrastructure.web.dto.CadastrarUsuarioRequest;
import com.kauan.imoveis_api.infrastructure.web.dto.UsuarioResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.kauan.imoveis_api.application.port.in.ConsultarPerfilUseCase;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final CadastrarUsuarioUseCase cadastrarUsuarioUseCase;
    private final ConsultarPerfilUseCase consultarPerfilUseCase;

    @PostMapping
    public ResponseEntity<UsuarioResponse> cadastrar(@Valid @RequestBody CadastrarUsuarioRequest request) {

        Usuario usuarioSalvo = cadastrarUsuarioUseCase.executar(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(UsuarioResponse.fromDomain(usuarioSalvo));
    }

        @GetMapping("/me")
    public ResponseEntity<UsuarioResponse> consultarMeuPerfil(Authentication authentication) {
        String email = authentication.getName();
        Usuario usuario = consultarPerfilUseCase.executar(email);
        return ResponseEntity.ok(UsuarioResponse.fromDomain(usuario));
    }
}