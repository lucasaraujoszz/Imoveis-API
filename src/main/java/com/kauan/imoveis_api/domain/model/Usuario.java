package com.kauan.imoveis_api.domain.model;

import com.kauan.imoveis_api.domain.enums.PerfilTipoEnum;
import com.kauan.imoveis_api.domain.exception.RegraNegocioException;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class Usuario {

    private final Long id;
    private final String nome;
    private final String email;
    private final String cpf;
    private final String senhaHash;
    private final Set<PerfilTipoEnum> perfis;

    public static Usuario criar(String nome, String email, String cpf, String senhaHash, Set<PerfilTipoEnum> perfis) {
        if (nome == null || nome.isBlank()) {
            throw new RegraNegocioException("Nome é obrigatório.");
        }
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new RegraNegocioException("E-mail inválido.");
        }
        String cpfLimpo = limparEValidarCpf(cpf);
        if (senhaHash == null || senhaHash.isBlank()) {
            throw new RegraNegocioException("Senha é obrigatória.");
        }
        if (perfis == null || perfis.isEmpty()) {
            throw new RegraNegocioException("O usuário deve possuir pelo menos um perfil.");
        }

        return new Usuario(null, nome.trim(), email.trim().toLowerCase(), cpfLimpo, senhaHash, new HashSet<>(perfis));
    }

    public static Usuario reconstituir(Long id, String nome, String email, String cpf, String senhaHash, Set<PerfilTipoEnum> perfis) {
        return new Usuario(id, nome, email, cpf, senhaHash, new HashSet<>(perfis));
    }

    private static String limparEValidarCpf(String cpf) {
        if (cpf == null) {
            throw new RegraNegocioException("CPF é obrigatório.");
        }
        String apenasDigitos = cpf.replaceAll("\\D", "");
        if (apenasDigitos.length() != 11) {
            throw new RegraNegocioException("CPF deve conter exatamente 11 dígitos numéricos.");
        }
        return apenasDigitos;
    }

    public boolean possuiPerfil(PerfilTipoEnum perfil) {
        return this.perfis.contains(perfil);
    }

    // Sobrescrevemos apenas este getter para garantir modo somente leitura
    public Set<PerfilTipoEnum> getPerfis() {
        return Collections.unmodifiableSet(perfis);
    }
}