package com.unsch.comedor.application.service;

import com.unsch.comedor.application.port.in.LoginUseCase;
import com.unsch.comedor.application.port.out.UsuarioRepository;
import com.unsch.comedor.domain.model.Usuario;
import java.util.Optional;

public class LoginService implements LoginUseCase {
    private final UsuarioRepository usuarioRepository;

    public LoginService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Usuario autenticar(String codigo, String password) {
        Optional<Usuario> usuarioOpt = usuarioRepository.buscarPorCodigo(codigo);
        if (usuarioOpt.isPresent()) {
            Usuario u = usuarioOpt.get();
            if (u.validarCredenciales(codigo, password)) {
                return u;
            }
        }
        return null;
    }
}