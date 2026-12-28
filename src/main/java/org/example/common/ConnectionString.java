package org.example.common;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class ConnectionString {
    public static String parseStringMySQL(ResultSet resultSet, String attribute) {
        try {
            return resultSet.getString(attribute);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static int parseIntMySQL(ResultSet resultSet, String attribute) {
        try {
            String value = resultSet.getString(attribute);
            if (value == null) {
                return 0;
            }
            return Integer.parseInt(value);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Date parseDateDB(ResultSet resultSet, String attribute) {
        try {
            java.sql.Date date = resultSet.getDate(attribute);
            if (date == null) {
                return null;
            }
            return new Date(date.getTime());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
