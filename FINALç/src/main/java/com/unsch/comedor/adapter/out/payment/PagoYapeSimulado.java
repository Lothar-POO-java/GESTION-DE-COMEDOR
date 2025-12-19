package com.unsch.comedor.adapter.out.payment;

import com.unsch.comedor.application.port.out.PasarelaPago;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Random;

// Implementa la interfaz de puerto de salida usando Swing
public class PagoYapeSimulado implements PasarelaPago {

    @Override
    public String procesarPago(double monto) {
        DialogoPagoYape dialog = new DialogoPagoYape(null, monto);
        dialog.setVisible(true);
        if (dialog.isPagoConfirmado()) {
            return dialog.getCodigo();
        }
        return null;
    }

    // Clase interna para el dialogo (o podría ser archivo separado)
    private static class DialogoPagoYape extends JDialog {
        private boolean pagoConfirmado = false;
        private String codigoGenerado = "";

        public DialogoPagoYape(Frame owner, double monto) {
            super(owner, "Yapear a Comedor UNSCH", true);
            setSize(320, 500);
            setLocationRelativeTo(owner);
            setLayout(new BorderLayout());
            setResizable(false);

            // UI simplificada para el ejemplo
            JPanel pnlHeader = new JPanel();
            pnlHeader.setBackground(new Color(116, 35, 132));
            JLabel lblTitulo = new JLabel("Yape", SwingConstants.CENTER);
            lblTitulo.setForeground(Color.WHITE);
            lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 20));
            pnlHeader.add(lblTitulo);
            add(pnlHeader, BorderLayout.NORTH);

            JPanel pnlBody = new JPanel();
            pnlBody.setLayout(new BoxLayout(pnlBody, BoxLayout.Y_AXIS));
            pnlBody.setBackground(Color.WHITE);
            pnlBody.setBorder(new EmptyBorder(20, 20, 20, 20));

            JLabel lblMonto = new JLabel("Total a pagar: S/ " + String.format("%.2f", monto));
            lblMonto.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Panel QR (Simplificado)
            JPanel pnlQR = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    g.setColor(Color.BLACK);
                    g.fillRect(50, 50, 50, 50); // Dummy QR
                }
            };
            pnlQR.setPreferredSize(new Dimension(150, 150));

            JTextField txtCodigo = new JTextField();
            txtCodigo.setMaximumSize(new Dimension(200, 30));

            pnlBody.add(lblMonto);
            pnlBody.add(pnlQR);
            pnlBody.add(new JLabel("Código de operación:"));
            pnlBody.add(txtCodigo);
            add(pnlBody, BorderLayout.CENTER);

            JButton btnYapear = new JButton("CONFIRMAR PAGO");
            btnYapear.setBackground(new Color(0, 200, 160));
            btnYapear.addActionListener(e -> {
                if (txtCodigo.getText().length() >= 4) {
                    pagoConfirmado = true;
                    codigoGenerado = txtCodigo.getText();
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Código inválido");
                }
            });
            add(btnYapear, BorderLayout.SOUTH);
        }

        public boolean isPagoConfirmado() { return pagoConfirmado; }
        public String getCodigo() { return codigoGenerado; }
    }
}