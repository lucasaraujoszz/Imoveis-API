package com.kauan.imoveis_api.application.port.out;

import com.kauan.imoveis_api.domain.model.Usuario;
import java.util.Optional; 

public interface UsuarioRepositoryPort {

    boolean existePorEmail(String email);

    boolean existePorCpf(String cpf);

    Usuario salvar(Usuario usuario);
    Optional<Usuario> buscarPorEmail(String email);
}