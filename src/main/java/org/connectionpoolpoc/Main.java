package org.connectionpoolpoc;

import org.connectionpoolpoc.connectionpool.ConnectionPoolV2;
import org.connectionpoolpoc.connectionpool.IConnectionPool;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws SQLException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        runWithConnectionPoolV2();
    }

    public static void runWithoutConnectionPool() {
        long startTimeInMillis = System.currentTimeMillis();
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i< 500; i++) {
            Thread thread = new Thread(() -> new WithoutConnectionPool().execute());
            threads.add(thread);
            thread.start();
        }

        for (Thread thread: threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }

        long timeTaken = System.currentTimeMillis() - startTimeInMillis;
        System.out.println("Time Taken - " + timeTaken + "ms");
    }

    public static void runWithConnectionPoolV2() throws SQLException {
        IConnectionPool connectionPool = new ConnectionPoolV2(10, 100);
        long startTimeInMillis = System.currentTimeMillis();
        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            Thread thread = new Thread( () -> new WithConnectionPool(connectionPool).execute());
            threads.add(thread);
            thread.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
        }

        long timeTaken = System.currentTimeMillis() - startTimeInMillis;
        System.out.println("Time taken - " + timeTaken + "ms");
    }
}