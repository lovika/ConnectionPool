package org.connectionpoolpoc.connectionpool;

import java.sql.Connection;
import java.sql.SQLException;

public interface IConnectionPool {
    public void putConnection(Connection connection) throws SQLException, InterruptedException;

    public Connection getConnection() throws InterruptedException, SQLException;
}
