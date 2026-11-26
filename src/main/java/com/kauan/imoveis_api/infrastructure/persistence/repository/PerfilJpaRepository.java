package com.kauan.imoveis_api.infrastructure.persistence.repository;

import com.kauan.imoveis_api.domain.enums.PerfilTipoEnum;
import com.kauan.imoveis_api.infrastructure.persistence.entity.PerfilJpaEntity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PerfilJpaRepository extends JpaRepository<PerfilJpaEntity, Short> {

    Optional<PerfilJpaEntity> findByNome(PerfilTipoEnum nome);
}