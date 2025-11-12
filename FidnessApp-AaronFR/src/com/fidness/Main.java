package com.fidness;

import com.fidness.gui.LoginFrame;
import com.fidness.negocio.GestionFidness;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GestionFidness gestion = new GestionFidness();
            new LoginFrame(gestion);
        });
    }
}