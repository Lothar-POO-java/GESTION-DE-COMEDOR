package com.unsch.comedor.adapter.out.memory;

import com.unsch.comedor.application.port.out.UsuarioRepository;
import com.unsch.comedor.domain.model.Administrador;
import com.unsch.comedor.domain.model.Estudiante;
import com.unsch.comedor.domain.model.Usuario;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioRepoMem implements UsuarioRepository {
    private final List<Usuario> usuarios = new ArrayList<>();

    public UsuarioRepoMem() {
        // Datos iniciales
        usuarios.add(new Estudiante("1001", "Juan Pérez (Estudiante)", "1234"));
        usuarios.add(new Administrador("admin", "Admin Comedor", "admin"));
    }

    @Override
    public Optional<Usuario> buscarPorCodigo(String codigo) {
        return usuarios.stream()
                .filter(u -> u.getCodigo().equals(codigo))
                .findFirst();
    }
}