package com.kauan.imoveis_api.application.port.in;

import com.kauan.imoveis_api.domain.model.Usuario;
import com.kauan.imoveis_api.infrastructure.web.dto.CadastrarUsuarioRequest;

public interface CadastrarUsuarioUseCase {

    Usuario executar(CadastrarUsuarioRequest command);
}