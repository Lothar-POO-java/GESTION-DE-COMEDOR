package com.unsch.comedor.application.port.out;

import com.unsch.comedor.domain.model.Usuario;
import java.util.Optional;

public interface UsuarioRepository {
    Optional<Usuario> buscarPorCodigo(String codigo);
}