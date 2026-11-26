package com.kauan.imoveis_api.infrastructure.security;

import com.kauan.imoveis_api.application.port.out.TokenPort;
import com.kauan.imoveis_api.domain.model.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;

@Component
public class JwtTokenAdapter implements TokenPort {

    private final SecretKey chaveSecreta;
    private final long expiracaoMs;

    public JwtTokenAdapter(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration}") long expiracaoMs
    ) {
        this.chaveSecreta = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expiracaoMs = expiracaoMs;
    }

    @Override
    public String gerarToken(Usuario usuario) {
        Date agora = new Date();
        Date dataExpiracao = new Date(agora.getTime() + expiracaoMs);

        List<String> perfis = usuario.getPerfis()
                .stream()
                .map(Enum::name)
                .toList();

        return Jwts.builder()
                .subject(usuario.getEmail())
                .claim("id", usuario.getId())
                .claim("perfis", perfis)
                .issuedAt(agora)
                .expiration(dataExpiracao)
                .signWith(chaveSecreta)
                .compact();
    }

    public boolean tokenValido(String token) {
        try {
            extrairClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public String extrairEmail(String token) {
        return extrairClaims(token).getSubject();
    }

    public List<String> extrairPerfis(String token) {
        List<?> perfis = extrairClaims(token).get("perfis", List.class);
        if (perfis == null) {
            return List.of();
        }
        return perfis.stream()
                .map(Object::toString)
                .toList();
    }

    private Claims extrairClaims(String token) {
        return Jwts.parser()
                .verifyWith(chaveSecreta)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}