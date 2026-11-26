package com.kauan.imoveis_api.application.port.in;

import com.kauan.imoveis_api.infrastructure.web.dto.LoginRequest;
import com.kauan.imoveis_api.infrastructure.web.dto.LoginResponse;

public interface LoginUseCase {

    LoginResponse executar(LoginRequest command);
}