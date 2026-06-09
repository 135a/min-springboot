package com.minspringboot.core.web;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;

/**
 * Core handler for dispatching HTTP requests to registered handler methods.
 */
public class DispatcherHandler implements HttpHandler {
    private final MappingRegistry mappingRegistry;

    public DispatcherHandler(MappingRegistry mappingRegistry) {
        this.mappingRegistry = mappingRegistry;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        HandlerMethod handlerMethod = mappingRegistry.getHandler(path);

        if (handlerMethod == null) {
            sendResponse(exchange, 404, "404 Not Found");
            return;
        }

        try {
            Method method = handlerMethod.getMethod();
            Object result = method.invoke(handlerMethod.getBean());
            
            String response = (result != null) ? result.toString() : "";
            sendResponse(exchange, 200, response);
        } catch (Exception e) {
            e.printStackTrace();
            sendResponse(exchange, 500, "500 Internal Server Error: " + e.getMessage());
        }
    }

    private void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(statusCode, bytes.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(bytes);
        }
    }
}
