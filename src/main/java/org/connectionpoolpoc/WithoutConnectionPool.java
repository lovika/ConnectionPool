package org.connectionpoolpoc;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class WithoutConnectionPool {

    public void execute() {
        try {
            Connection conn = ConnectionProvider.getConnection();

            Statement statement = conn.createStatement();
            ResultSet rs = statement.executeQuery("SELECT SLEEP(0.01)");

            if (rs.next()) {
                System.out.println("SLEEP executed successfully");
            }

            rs.close();
            statement.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
