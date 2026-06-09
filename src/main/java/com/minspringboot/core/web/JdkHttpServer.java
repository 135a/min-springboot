package com.minspringboot.core.web;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.concurrent.Executors;

/**
 * {@link WebServer} implementation using JDK's built-in {@link HttpServer}.
 */
public class JdkHttpServer implements WebServer {

    private final int port;
    private final MappingRegistry mappingRegistry;
    private HttpServer server;

    public JdkHttpServer(int port, MappingRegistry mappingRegistry) {
        this.port = port;
        this.mappingRegistry = mappingRegistry;
    }

    @Override
    public void start() {
        try {
            server = HttpServer.create(new InetSocketAddress(port), 0);
            server.createContext("/", new DispatcherHandler(mappingRegistry));
            server.setExecutor(Executors.newFixedThreadPool(10));
            server.start();
            System.out.println("JdkHttpServer started on port " + getPort());
        } catch (IOException e) {
            throw new WebServerException("Failed to start JdkHttpServer", e);
        }
    }

    @Override
    public void stop() {
        if (server != null) {
            server.stop(0);
        }
    }

    @Override
    public int getPort() {
        if (server != null) {
            return server.getAddress().getPort();
        }
        return port;
    }
}
