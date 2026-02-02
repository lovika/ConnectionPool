package org.connectionpoolpoc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionProvider {

    public static Connection getConnection() throws SQLException {
       String url = "jdbc:mysql://localhost:3306/test";
       String userName = "test";
       String password = "test";
       return DriverManager.getConnection(url, userName, password);
    }
}
