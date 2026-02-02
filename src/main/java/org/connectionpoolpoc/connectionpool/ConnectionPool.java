package org.connectionpoolpoc.connectionpool;

import org.connectionpoolpoc.ConnectionProvider;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Queue;

public class ConnectionPool implements IConnectionPool {

    private Queue<Connection> connections;

    public ConnectionPool(Queue<Connection> connections) {
        this.connections = connections;
    }

    public void addConnection() throws SQLException {
        connections.add(ConnectionProvider.getConnection());
    }

    public Connection getConnection() throws InterruptedException {
        synchronized (this) {
            while (connections.isEmpty())
                wait();
        }
        return connections.poll();
    }

    public void putConnection(Connection connection) {
        synchronized (this) {
            connections.add(connection);
            notify();
        }
    }
}
