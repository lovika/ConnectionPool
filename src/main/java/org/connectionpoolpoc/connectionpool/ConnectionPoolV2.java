package org.connectionpoolpoc.connectionpool;

import org.connectionpoolpoc.ArrayBlockingQueue;
import org.connectionpoolpoc.ConnectionProvider;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class ConnectionPoolV2 implements IConnectionPool {
    private static final int MIN_CONN = 5;
    private static final int MAX_CONN = 10;

    private final int minConnections;
    private final int maxConnections;

    private final ArrayBlockingQueue<Connection> queue;

    private final AtomicInteger counter;

    public ConnectionPoolV2() throws SQLException {
        minConnections = MIN_CONN;
        maxConnections = MAX_CONN;
        this.queue = getBoundedBlockingQueue();
        counter = new AtomicInteger(this.queue.size());
    }

    public ConnectionPoolV2(int minConn, int maxConn) throws SQLException {
        minConnections = minConn;
        maxConnections = maxConn;
        this.queue = getBoundedBlockingQueue();
        counter = new AtomicInteger(this.queue.size());
    }

    @Override
    public void putConnection(Connection connection) {
        queue.enqueueWithoutWait(connection);
        counter.incrementAndGet();
    }

    private void putConnectionIfRequired() throws SQLException {
        if(queue.size() == 0 && counter.get() < maxConnections) {
            synchronized (this) {
                if(queue.size() == 0 && counter.get() < maxConnections) {
                    queue.enqueueWithoutWait(ConnectionProvider.getConnection());
                    counter.incrementAndGet();
                }
            }
        }
    }

    @Override
    public Connection getConnection() throws InterruptedException, SQLException {
        putConnectionIfRequired();

        synchronized (this) {
            Connection connection = queue.dequeue();
            counter.decrementAndGet();
            return connection;
        }

    }

    private ArrayBlockingQueue<Connection> getBoundedBlockingQueue() throws SQLException {
        final ArrayBlockingQueue<Connection> queue;
        final ArrayList<Connection> conns = new ArrayList<>();
        for (int i = 0; i < minConnections; i++) {
            conns.add(ConnectionProvider.getConnection());
        }
        queue = new ArrayBlockingQueue<>(conns, maxConnections);
        return queue;
    }
}
