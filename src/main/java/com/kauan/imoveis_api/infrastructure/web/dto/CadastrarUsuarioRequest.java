package com.kauan.imoveis_api.infrastructure.web.dto;

import com.kauan.imoveis_api.domain.enums.PerfilTipoEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record CadastrarUsuarioRequest(
        @NotBlank(message = "Nome é obrigatório.")
        String nome,

        @NotBlank(message = "E-mail é obrigatório.")
        @Email(message = "E-mail inválido.")
        String email,

        @NotBlank(message = "CPF é obrigatório.")
        String cpf,

        @NotBlank(message = "Senha é obrigatória.")
        @Size(min = 6, message = "A senha deve ter no mínimo 6 caracteres.")
        String senha,   
        
        @NotEmpty(message = "Informe pelo menos um perfil.")
        Set<PerfilTipoEnum> perfis

        
) {
}