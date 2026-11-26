package com.kauan.imoveis_api.infrastructure.persistence.adapter;

import com.kauan.imoveis_api.application.port.out.UsuarioRepositoryPort;
import com.kauan.imoveis_api.domain.enums.PerfilTipoEnum;
import com.kauan.imoveis_api.domain.exception.RecursoNaoEncontradoException;
import com.kauan.imoveis_api.domain.model.Usuario;
import com.kauan.imoveis_api.infrastructure.persistence.entity.PerfilJpaEntity;
import com.kauan.imoveis_api.infrastructure.persistence.entity.UsuarioJpaEntity;
import com.kauan.imoveis_api.infrastructure.persistence.repository.PerfilJpaRepository;
import com.kauan.imoveis_api.infrastructure.persistence.repository.UsuarioJpaRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UsuarioPersistenceAdapter implements UsuarioRepositoryPort {

    private final UsuarioJpaRepository usuarioJpaRepository;
    private final PerfilJpaRepository perfilJpaRepository;


     @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioJpaRepository.findByEmail(email)
                .map(this::paraDominio);
    }

    @Override
    public boolean existePorEmail(String email) {
        return usuarioJpaRepository.existsByEmail(email);
    }

    @Override
    public boolean existePorCpf(String cpf) {
        return usuarioJpaRepository.existsByCpf(cpf);
    }

    @Override
    public Usuario salvar(Usuario usuario) {
        UsuarioJpaEntity entity = new UsuarioJpaEntity();
        entity.setNome(usuario.getNome());
        entity.setEmail(usuario.getEmail());
        entity.setCpf(usuario.getCpf());
        entity.setSenhaHash(usuario.getSenhaHash());

        Set<PerfilJpaEntity> perfisEntity = new HashSet<>();
        for (PerfilTipoEnum perfilEnum : usuario.getPerfis()) {
            PerfilJpaEntity perfil = perfilJpaRepository.findByNome(perfilEnum)
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Perfil não encontrado: " + perfilEnum));
            perfisEntity.add(perfil);
        }
        entity.setPerfis(perfisEntity);

        UsuarioJpaEntity salvo = usuarioJpaRepository.save(entity);
        return paraDominio(salvo);
    }

        
         private Usuario paraDominio(UsuarioJpaEntity entity) {
        Set<PerfilTipoEnum> perfis = new HashSet<>();
        for (PerfilJpaEntity perfil : entity.getPerfis()) {
            perfis.add(perfil.getNome());
        }

        return Usuario.reconstituir(
                entity.getId(),
                entity.getNome(),
                entity.getEmail(),
                entity.getCpf(),
                entity.getSenhaHash(),
                perfis
        );
    }
}