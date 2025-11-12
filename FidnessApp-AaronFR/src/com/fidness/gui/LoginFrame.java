package com.fidness.gui;

import com.fidness.modelo.Usuario;
import com.fidness.negocio.GestionFidness;
import com.fidness.modelo.UsuarioNoEncontradoException;
import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {
    private GestionFidness gestion;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginFrame(GestionFidness gestion) {
        this.gestion = gestion;
        setTitle("Fidness - Inicio de Sesión");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        setLayout(new GridLayout(3, 2, 10, 10));
        
        txtUsuario = new JTextField(15);
        txtPassword = new JPasswordField(15);
        btnLogin = new JButton("Iniciar Sesión");

        add(new JLabel("Usuario:"));
        add(txtUsuario);
        add(new JLabel("Contraseña:"));
        add(txtPassword);
        add(new JLabel(""));
        add(btnLogin);
        
        btnLogin.addActionListener(e -> intentarLogin());
        
        setVisible(true);
    }
    
    private void intentarLogin() {
        String user = txtUsuario.getText();
        String pass = new String(txtPassword.getPassword());
        
        try {
            Usuario usuario = gestion.login(user, pass);
            JOptionPane.showMessageDialog(this, "Bienvenido, " + usuario.getNombreUsuario() + "!", "Login Exitoso", JOptionPane.INFORMATION_MESSAGE);
            
            new MainFrame(gestion, usuario);
            this.dispose();
            
        } catch (UsuarioNoEncontradoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de Login", JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
        }
    }
}