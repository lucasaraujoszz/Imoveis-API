package com.kauan.imoveis_api.infrastructure.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kauan.imoveis_api.infrastructure.persistence.entity.UsuarioJpaEntity;
import java.util.Optional;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioJpaEntity, Long> {

    boolean existsByEmail(String email);

    boolean existsByCpf(String cpf);

     Optional<UsuarioJpaEntity> findByEmail(String email);
} 