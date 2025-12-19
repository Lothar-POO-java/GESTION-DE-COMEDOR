package com.unsch.comedor.adapter.in.swing;

import com.unsch.comedor.application.port.in.AdminUseCase;
import com.unsch.comedor.bootstrap.SistemaComedorUNSCHApp;
import com.unsch.comedor.domain.model.Administrador;
import com.unsch.comedor.domain.model.Turno;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VentanaAdmin extends JFrame {
    private final AdminUseCase adminUseCase;
    private final SistemaComedorUNSCHApp app;
    private JTable tabla;
    private DefaultTableModel modelo;
    private JLabel lblHora;

    public VentanaAdmin(Administrador admin, AdminUseCase adminUseCase, SistemaComedorUNSCHApp app) {
        this.adminUseCase = adminUseCase;
        this.app = app;

        setTitle("Panel Administrativo - UNSCH");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // Header
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(Color.DARK_GRAY);
        JLabel lblTitle = new JLabel(" ADMIN PANEL", SwingConstants.CENTER);
        lblTitle.setForeground(Color.WHITE);
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> { dispose(); app.iniciar(); });

        pnlHeader.add(lblTitle, BorderLayout.CENTER);
        pnlHeader.add(btnLogout, BorderLayout.EAST);
        add(pnlHeader, BorderLayout.NORTH);

        // Tabla
        modelo = new DefaultTableModel(new String[]{"Turno", "Horario", "Stock"}, 0);
        tabla = new JTable(modelo);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // Acciones
        JPanel pnlActions = new JPanel();
        JButton btnReponer = new JButton("Reponer Stock (+50)");
        btnReponer.addActionListener(e -> {
            int row = tabla.getSelectedRow();
            if (row >= 0) {
                adminUseCase.reponerStock(row, 50);
                actualizarTabla();
            }
        });

        // Simulador de Reloj
        JButton btnSim5 = new JButton("05:00");
        JButton btnSim11 = new JButton("11:00");
        JButton btnSim17 = new JButton("17:00");
        btnSim5.addActionListener(e -> setHora(5));
        btnSim11.addActionListener(e -> setHora(11));
        btnSim17.addActionListener(e -> setHora(17));

        pnlActions.add(btnReponer);
        pnlActions.add(new JLabel(" | Simular: "));
        pnlActions.add(btnSim5);
        pnlActions.add(btnSim11);
        pnlActions.add(btnSim17);
        add(pnlActions, BorderLayout.SOUTH);

        actualizarTabla();
    }

    private void setHora(int h) {
        adminUseCase.adelantarReloj(h);
        JOptionPane.showMessageDialog(this, "Hora actualizada a " + h + ":00");
    }

    private void actualizarTabla() {
        modelo.setRowCount(0);
        List<Turno> turnos = adminUseCase.obtenerEstadoTurnos();
        for (Turno t : turnos) {
            modelo.addRow(new Object[]{t.getNombre(), t.getHorarioVenta(), t.getStock()});
        }
    }
}