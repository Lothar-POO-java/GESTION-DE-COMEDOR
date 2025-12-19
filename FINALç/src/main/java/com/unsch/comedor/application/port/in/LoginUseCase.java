package com.unsch.comedor.application.port.in;

import com.unsch.comedor.domain.model.Usuario;

public interface LoginUseCase {
    Usuario autenticar(String codigo, String password);
}