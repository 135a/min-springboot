package com.minspringboot.core.web;

/**
 * Interface for an embedded web server.
 */
public interface WebServer {
    /**
     * Start the server.
     */
    void start();

    /**
     * Stop the server.
     */
    void stop();

    /**
     * Get the port the server is listening on.
     */
    int getPort();
}
