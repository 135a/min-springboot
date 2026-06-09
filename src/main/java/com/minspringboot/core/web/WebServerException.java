package com.minspringboot.core.web;

/**
 * Exception thrown when a web server error occurs.
 */
public class WebServerException extends RuntimeException {
    public WebServerException(String message) {
        super(message);
    }

    public WebServerException(String message, Throwable cause) {
        super(message, cause);
    }
}
