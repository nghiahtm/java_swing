package org.example.config;

import org.example.common.constants.ConnectorConstants;
import org.example.common.constants.StringConstants;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;

import static java.sql.DriverManager.getConnection;

public class ConnectorDB {
    private static ConnectorDB instance;
    public static Connection connection;

    private ConnectorDB() {
        try {
            connection = getConnection(
                    ConnectorConstants.localhost,
                    ConnectorConstants.user,
                    ConnectorConstants.password);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, StringConstants.dbConnectError, "Lỗi", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }

    public static ConnectorDB getInstance() {
        if (instance == null) {
            instance = new ConnectorDB();
        }
        return instance;
    }
}
