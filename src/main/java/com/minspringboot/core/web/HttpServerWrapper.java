package com.minspringboot.core.web;

import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.concurrent.Executors;

/**
 * Wrapper for the built-in JDK HttpServer.
 */
public class HttpServerWrapper {
    private HttpServer server;
    private final MappingRegistry mappingRegistry;

    public HttpServerWrapper(MappingRegistry mappingRegistry) {
        this.mappingRegistry = mappingRegistry;
    }

    public void start(int port) throws IOException {
        server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", new DispatcherHandler(mappingRegistry));
        server.setExecutor(Executors.newFixedThreadPool(10));
        server.start();
        System.out.println("Server started on port " + port);
    }

    public void stop() {
        if (server != null) {
            server.stop(0);
        }
    }
}
