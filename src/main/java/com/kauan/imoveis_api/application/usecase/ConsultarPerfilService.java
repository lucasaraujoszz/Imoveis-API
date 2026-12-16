package com.kauan.imoveis_api.application.usecase;

import com.kauan.imoveis_api.application.port.in.ConsultarPerfilUseCase;
import com.kauan.imoveis_api.application.port.out.UsuarioRepositoryPort;
import com.kauan.imoveis_api.domain.exception.RecursoNaoEncontradoException;
import com.kauan.imoveis_api.domain.model.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConsultarPerfilService implements ConsultarPerfilUseCase {

    private final UsuarioRepositoryPort usuarioRepositoryPort;

    @Override
    public Usuario executar(String email) {
        return usuarioRepositoryPort.buscarPorEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado."));
    }
}