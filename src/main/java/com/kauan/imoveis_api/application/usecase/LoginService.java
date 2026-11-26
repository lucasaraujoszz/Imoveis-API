package com.kauan.imoveis_api.application.usecase;

import com.kauan.imoveis_api.application.port.in.LoginUseCase;
import com.kauan.imoveis_api.application.port.out.PasswordEncoderPort;
import com.kauan.imoveis_api.application.port.out.TokenPort;
import com.kauan.imoveis_api.application.port.out.UsuarioRepositoryPort;
import com.kauan.imoveis_api.domain.exception.CredenciaisInvalidasException;
import com.kauan.imoveis_api.domain.model.Usuario;
import com.kauan.imoveis_api.infrastructure.web.dto.LoginRequest;
import com.kauan.imoveis_api.infrastructure.web.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LoginService implements LoginUseCase {

    private final UsuarioRepositoryPort usuarioRepositoryPort;
    private final PasswordEncoderPort passwordEncoderPort;
    private final TokenPort tokenPort;

    @Value("${jwt.expiration}")
    private long expiracaoMs;

    @Override
    public LoginResponse executar(LoginRequest command) {
        String emailNormalizado = command.email().trim().toLowerCase();

        Usuario usuario = usuarioRepositoryPort.buscarPorEmail(emailNormalizado)
                .orElseThrow(() -> new CredenciaisInvalidasException("E-mail ou senha inválidos."));

        boolean senhaValida = passwordEncoderPort.conferir(command.senha(), usuario.getSenhaHash());
        if (!senhaValida) {
            throw new CredenciaisInvalidasException("E-mail ou senha inválidos.");
        }

        String token = tokenPort.gerarToken(usuario);

        Set<String> perfis = usuario.getPerfis().stream()
                .map(Enum::name)
                .collect(Collectors.toSet());

        return new LoginResponse(token, "Bearer", expiracaoMs, perfis);
    }
}