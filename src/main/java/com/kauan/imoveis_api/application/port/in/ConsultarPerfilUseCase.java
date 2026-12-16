package com.kauan.imoveis_api.application.port.in;

import com.kauan.imoveis_api.domain.model.Usuario;

public interface ConsultarPerfilUseCase {

    Usuario executar(String email);
}