package com.unsch.comedor.adapter.in.swing;

import com.unsch.comedor.application.port.in.CompraUseCase;
import com.unsch.comedor.application.port.out.Reloj;
import com.unsch.comedor.bootstrap.SistemaComedorUNSCHApp;
import com.unsch.comedor.domain.model.Estudiante;
import com.unsch.comedor.domain.model.Ticket;
import com.unsch.comedor.domain.model.Turno;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.List;

public class VentanaEstudiante extends JFrame {
    private final Estudiante estudiante;
    private final CompraUseCase compraUseCase;
    private final Reloj reloj;
    private final SistemaComedorUNSCHApp app;

    private JTextArea txtTicket;
    private JLabel lblHora;
    private List<Turno> turnosActuales;
    private JButton[] botonesTurno;
    private JButton btnPase;

    public VentanaEstudiante(Estudiante estudiante, CompraUseCase compraUseCase, Reloj reloj, SistemaComedorUNSCHApp app) {
        this.estudiante = estudiante;
        this.compraUseCase = compraUseCase;
        this.reloj = reloj;
        this.app = app;
        this.turnosActuales = compraUseCase.obtenerTurnos();

        setTitle("Portal Estudiante - UNSCH");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // Header
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(new Color(128, 0, 0));
        pnlHeader.setBorder(new EmptyBorder(15, 20, 15, 20));
        JLabel lblTitulo = new JLabel("GESTIÓN DE COMEDOR - ESTUDIANTE");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));

        JButton btnLogout = new JButton("Salir");
        btnLogout.addActionListener(e -> {
            dispose();
            app.iniciar(); // Volver al login
        });

        pnlHeader.add(lblTitulo, BorderLayout.WEST);
        pnlHeader.add(btnLogout, BorderLayout.EAST);
        add(pnlHeader, BorderLayout.NORTH);

        // Body
        JPanel pnlCentral = new JPanel(new GridLayout(1, 2, 20, 20));
        JPanel pnlVentas = new JPanel(new GridLayout(5, 1, 10, 10));
        pnlVentas.setBorder(new TitledBorder("Menú del Día"));

        botonesTurno = new JButton[turnosActuales.size()];
        for (int i = 0; i < turnosActuales.size(); i++) {
            Turno t = turnosActuales.get(i);
            JButton btn = new JButton("<html><center><b>" + t.getNombre() + "</b><br>S/ " + t.getPrecio() + "</center></html>");
            int finalI = i;
            btn.addActionListener(e -> comprarTicket(t));
            botonesTurno[i] = btn;
            pnlVentas.add(btn);
        }

        btnPase = new JButton("<html><center><b>PASE SEMANAL</b><br>S/ 10.00</center></html>");
        btnPase.setBackground(new Color(255, 245, 210));
        btnPase.addActionListener(e -> comprarPase());
        pnlVentas.add(btnPase);

        txtTicket = new JTextArea();
        txtTicket.setEditable(false);
        txtTicket.setFont(new Font("Monospaced", Font.BOLD, 12));

        pnlCentral.add(pnlVentas);
        pnlCentral.add(new JScrollPane(txtTicket));
        add(pnlCentral, BorderLayout.CENTER);

        // Footer
        JPanel pnlFooter = new JPanel();
        lblHora = new JLabel("Hora: " + reloj.getHoraActual());
        JButton btnRefresh = new JButton("Actualizar Estado");
        btnRefresh.addActionListener(e -> actualizarEstado());

        pnlFooter.add(lblHora);
        pnlFooter.add(btnRefresh);
        add(pnlFooter, BorderLayout.SOUTH);

        actualizarEstado();
    }

    private void actualizarEstado() {
        lblHora.setText("Hora: " + reloj.getHoraActual());
        for (int i = 0; i < turnosActuales.size(); i++) {
            Turno t = turnosActuales.get(i);
            // Lógica de UI que depende del modelo
            boolean disponible = t.esHoraVenta(reloj.getHoraActual()) && t.hayStock();
            botonesTurno[i].setEnabled(disponible);
        }
    }

    private void comprarTicket(Turno turno) {
        try {
            Ticket t = compraUseCase.comprarTicketUnitario(estudiante, turno);
            if (t != null) {
                txtTicket.setText(t.getDetalleFormateado());
                JOptionPane.showMessageDialog(this, "Compra Exitosa");
                actualizarEstado();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void comprarPase() {
        Ticket t = compraUseCase.comprarPaseSemanal(estudiante);
        if (t != null) {
            txtTicket.setText(t.getDetalleFormateado());
            JOptionPane.showMessageDialog(this, "Pase Semanal Adquirido");
        }
    }
}