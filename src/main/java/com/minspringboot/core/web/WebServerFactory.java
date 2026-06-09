package com.minspringboot.core.web;

/**
 * Factory interface for creating a {@link WebServer}.
 */
public interface WebServerFactory {
    /**
     * Get a {@link WebServer} instance.
     * @return the web server
     */
    WebServer getWebServer();
}
