package com.kauan.imoveis_api.application.port.out;

public interface PasswordEncoderPort {

    String codificar(String senhaPura);

    boolean conferir(String senhaPura, String senhaHash);

}