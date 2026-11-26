package com.kauan.imoveis_api.infrastructure.web.advice;

import com.kauan.imoveis_api.domain.exception.AcessoNegadoException;
import com.kauan.imoveis_api.domain.exception.RecursoNaoEncontradoException;
import com.kauan.imoveis_api.domain.exception.RegraNegocioException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.kauan.imoveis_api.domain.exception.CredenciaisInvalidasException;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<ErroResponse> tratarRegraNegocio(RegraNegocioException ex) {
        return responder(HttpStatus.BAD_REQUEST, "Regra de negócio violada", ex.getMessage());
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResponse> tratarNaoEncontrado(RecursoNaoEncontradoException ex) {
        return responder(HttpStatus.NOT_FOUND, "Recurso não encontrado", ex.getMessage());
    }

    @ExceptionHandler(AcessoNegadoException.class)
    public ResponseEntity<ErroResponse> tratarAcessoNegado(AcessoNegadoException ex) {
        return responder(HttpStatus.FORBIDDEN, "Acesso negado", ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> tratarValidacaoDto(MethodArgumentNotValidException ex) {
        String mensagens = ex.getBindingResult().getFieldErrors().stream()
                .map(erro -> erro.getField() + ": " + erro.getDefaultMessage())
                .collect(Collectors.joining("; "));

        return responder(HttpStatus.BAD_REQUEST, "Erro de validação", mensagens);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> tratarErroInesperado(Exception ex) {
        return responder(HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno", "Ocorreu um erro inesperado no servidor.");
    }

    @ExceptionHandler(CredenciaisInvalidasException.class)
public ResponseEntity<ErroResponse> tratarCredenciaisInvalidas(CredenciaisInvalidasException ex) {
    return responder(HttpStatus.UNAUTHORIZED, "Credenciais inválidas", ex.getMessage());
}

    private ResponseEntity<ErroResponse> responder(HttpStatus status, String erro, String mensagem) {
        ErroResponse body = new ErroResponse(status.value(), erro, mensagem, LocalDateTime.now());
        return ResponseEntity.status(status).body(body);
    }

    public record ErroResponse(
            int status,
            String erro,
            String mensagem,
            LocalDateTime timestamp
    ) {
    }
}