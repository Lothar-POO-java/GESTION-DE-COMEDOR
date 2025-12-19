package com.unsch.comedor.adapter.in.swing;

import com.unsch.comedor.application.port.in.LoginUseCase;
import com.unsch.comedor.bootstrap.SistemaComedorUNSCHApp;
import com.unsch.comedor.domain.model.Administrador;
import com.unsch.comedor.domain.model.Estudiante;
import com.unsch.comedor.domain.model.Usuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final LoginUseCase loginUseCase;
    private final SistemaComedorUNSCHApp app;

    public LoginFrame(LoginUseCase loginUseCase, SistemaComedorUNSCHApp app) {
        this.loginUseCase = loginUseCase;
        this.app = app;

        setTitle("Intranet UNSCH - Acceso Comedor");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        setLayout(new GridBagLayout());
        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JTextField txtUser = new JTextField("1001");
        JPasswordField txtPass = new JPasswordField("1234");
        JButton btnLogin = new JButton("INGRESAR");

        btnLogin.addActionListener(e -> {
            Usuario usuario = loginUseCase.autenticar(txtUser.getText(), new String(txtPass.getPassword()));
            if (usuario != null) {
                dispose();
                if (usuario instanceof Administrador) {
                    app.mostrarAdminFrame((Administrador) usuario);
                } else {
                    app.mostrarEstudianteFrame((Estudiante) usuario);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Credenciales incorrectas");
            }
        });

        // Checkbox para demo rapido
        JCheckBox chkAdmin = new JCheckBox("Modo Admin");
        chkAdmin.addActionListener(e -> {
            if(chkAdmin.isSelected()) { txtUser.setText("admin"); txtPass.setText("admin"); }
            else { txtUser.setText("1001"); txtPass.setText("1234"); }
        });

        panel.add(new JLabel("Usuario:"));
        panel.add(txtUser);
        panel.add(new JLabel("Contraseña:"));
        panel.add(txtPass);
        panel.add(chkAdmin);
        panel.add(btnLogin);
        add(panel);
    }
}