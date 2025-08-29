package com.javarush.lesson08;

import com.javarush.lesson07.Cnn;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class CnnPool {

    private final ArrayList<Connection> connections;
    private final BlockingQueue<Connection> connectionQueue;

    public CnnPool(int poolSize) {
        connections = new ArrayList<>();
        connectionQueue = new ArrayBlockingQueue<>(poolSize);
        try {
            for (int i = 0; i < poolSize; i++) {
                Connection connection = Cnn.get();
                Object proxyConnection = Proxy.newProxyInstance(
                        CnnPool.class.getClassLoader(),
                        new Class<?>[]{Connection.class},
                        (proxy, method, args) ->
                                getProxy((Connection) proxy, method, args, connection));
                connections.add(connection);
                connectionQueue.add((Connection) proxyConnection);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Object getProxy(Connection proxy, Method method, Object[] args, Connection connection) throws IllegalAccessException, InvocationTargetException {
        if ("close".equals(method.getName())) {
            return connectionQueue.add(proxy);
        } else {
            return method.invoke(connection, args);
        }
    }

    public Connection getConnection() throws SQLException {
        try {
            return connectionQueue.take();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void destroy() {
        connections.forEach(c -> {
            try {
                c.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        });
    }
}
