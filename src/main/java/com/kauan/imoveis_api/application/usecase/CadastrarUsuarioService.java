package com.kauan.imoveis_api.application.usecase;

import com.kauan.imoveis_api.application.port.in.CadastrarUsuarioUseCase;
import com.kauan.imoveis_api.application.port.out.PasswordEncoderPort;
import com.kauan.imoveis_api.application.port.out.UsuarioRepositoryPort;
import com.kauan.imoveis_api.domain.exception.RegraNegocioException;
import com.kauan.imoveis_api.domain.model.Usuario;
import com.kauan.imoveis_api.infrastructure.web.dto.CadastrarUsuarioRequest;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CadastrarUsuarioService implements CadastrarUsuarioUseCase {

    private final UsuarioRepositoryPort usuarioRepositoryPort;
    private final PasswordEncoderPort passwordEncoderPort;

    @Override
    @Transactional
    public Usuario executar(CadastrarUsuarioRequest command) {
        if (command.senha() == null || command.senha().isBlank()) {
            throw new RegraNegocioException("Senha é obrigatória.");
        }

        String senhaHash = passwordEncoderPort.codificar(command.senha());

        Usuario usuario = Usuario.criar(
                command.nome(),
                command.email(),
                command.cpf(),
                senhaHash,
                command.perfis()
        );

        if (usuarioRepositoryPort.existePorEmail(usuario.getEmail())) {
            throw new RegraNegocioException("Já existe um usuário cadastrado com este e-mail.");
        }

        if (usuarioRepositoryPort.existePorCpf(usuario.getCpf())) {
            throw new RegraNegocioException("Já existe um usuário cadastrado com este CPF.");
        }

        return usuarioRepositoryPort.salvar(usuario);
    }
}