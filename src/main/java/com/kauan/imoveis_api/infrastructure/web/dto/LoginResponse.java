package com.kauan.imoveis_api.infrastructure.web.dto; // ajuste para o pacote do seu projeto

import java.util.Set;

public record LoginResponse(
        String token,
        String tipo,
        Long expiracaoMs,
        Set<String> perfis
) {
}