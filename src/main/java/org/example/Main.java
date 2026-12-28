package org.example;

import org.example.common.AppTheme;
import org.example.config.ConnectorDB;
import org.example.presentations.LoginScreen.LoginFrame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        AppTheme.setup();
        ConnectorDB.getInstance();
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
