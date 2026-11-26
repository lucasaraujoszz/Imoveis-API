package com.kauan.imoveis_api.application.port.out;

import com.kauan.imoveis_api.domain.model.Usuario;

public interface TokenPort {

    String gerarToken(Usuario usuario);
}