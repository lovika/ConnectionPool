package org.connectionpoolpoc;

import org.connectionpoolpoc.connectionpool.ConnectionPool;
import org.connectionpoolpoc.connectionpool.IConnectionPool;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class WithConnectionPool {

    private final IConnectionPool connectionPool;

    public WithConnectionPool(IConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
    }

    public void execute() {
        try {
            Connection connection = connectionPool.getConnection();
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery("SELECT SLEEP(0.01)");

            if (rs.next()) {
                System.out.println("SLEEP executed successfully");
            }

            rs.close();
            statement.close();
            connectionPool.putConnection(connection);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
