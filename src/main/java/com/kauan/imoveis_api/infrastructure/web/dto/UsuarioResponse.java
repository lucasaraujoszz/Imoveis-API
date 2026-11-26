package com.kauan.imoveis_api.infrastructure.web.dto;

import com.kauan.imoveis_api.domain.enums.PerfilTipoEnum;
import com.kauan.imoveis_api.domain.model.Usuario;

import java.util.Set;

public record UsuarioResponse(
        Long id,
        String nome,
        String email,
        String cpf,
        Set<PerfilTipoEnum> perfis
) {
    public static UsuarioResponse fromDomain(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getCpf(),
                usuario.getPerfis()
        );
    }
}