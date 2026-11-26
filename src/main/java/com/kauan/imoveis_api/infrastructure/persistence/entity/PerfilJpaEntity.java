package com.kauan.imoveis_api.infrastructure.persistence.entity;

import com.kauan.imoveis_api.domain.enums.PerfilTipoEnum;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "perfis")
@Getter
@Setter
@NoArgsConstructor
public class PerfilJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Short id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true, length = 30)
    private PerfilTipoEnum nome;

    @Column(length = 150)
    private String descricao;
}