package com.unsch.comedor.bootstrap;

import com.unsch.comedor.adapter.in.swing.LoginFrame;
import com.unsch.comedor.adapter.in.swing.VentanaAdmin;
import com.unsch.comedor.adapter.in.swing.VentanaEstudiante;
import com.unsch.comedor.adapter.out.memory.RelojMem;
import com.unsch.comedor.adapter.out.memory.TicketRepoMem;
import com.unsch.comedor.adapter.out.memory.TurnoRepoMem;
import com.unsch.comedor.adapter.out.memory.UsuarioRepoMem;
import com.unsch.comedor.adapter.out.payment.PagoYapeSimulado;
import com.unsch.comedor.application.service.AdminService;
import com.unsch.comedor.application.service.CompraService;
import com.unsch.comedor.application.service.LoginService;
import com.unsch.comedor.domain.model.Administrador;
import com.unsch.comedor.domain.model.Estudiante;

import javax.swing.*;

public class SistemaComedorUNSCHApp {

    // Dependencias (Singletons en memoria)
    private final UsuarioRepoMem usuarioRepo = new UsuarioRepoMem();
    private final TurnoRepoMem turnoRepo = new TurnoRepoMem();
    private final TicketRepoMem ticketRepo = new TicketRepoMem();
    private final RelojMem reloj = new RelojMem();
    private final PagoYapeSimulado pasarela = new PagoYapeSimulado();

    // Servicios
    private final LoginService loginService = new LoginService(usuarioRepo);
    private final CompraService compraService = new CompraService(turnoRepo, ticketRepo, reloj, pasarela);
    private final AdminService adminService = new AdminService(turnoRepo, reloj);

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception e){}
        SwingUtilities.invokeLater(() -> new SistemaComedorUNSCHApp().iniciar());
    }

    public void iniciar() {
        new LoginFrame(loginService, this).setVisible(true);
    }

    public void mostrarEstudianteFrame(Estudiante estudiante) {
        new VentanaEstudiante(estudiante, compraService, reloj, this).setVisible(true);
    }

    public void mostrarAdminFrame(Administrador admin) {
        new VentanaAdmin(admin, adminService, this).setVisible(true);
    }
}