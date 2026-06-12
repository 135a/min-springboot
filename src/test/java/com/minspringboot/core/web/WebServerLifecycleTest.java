package com.minspringboot.core.web;

import com.minspringboot.core.annotation.RequestMapping;
import com.minspringboot.core.annotation.RestController;
import com.minspringboot.core.context.AnnotationConfigApplicationContext;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.ServerSocket;

import static org.junit.jupiter.api.Assertions.*;

public class WebServerLifecycleTest {

    @Test
    public void testWebServerAutomaticStartup() {
        // This will start the server on 8080
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.minspringboot.core.web")) {
            // Check if port 8080 is occupied
            assertFalse(isPortAvailable(8080), "Port 8080 should be occupied by the server");
        }
        
        // After closing, the port should be available again
        assertTrue(isPortAvailable(8080), "Port 8080 should be available after context is closed");
    }

    private boolean isPortAvailable(int port) {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    @RestController
    public static class LifecycleTestController {
        @RequestMapping("/test-lifecycle")
        public String test() {
            return "ok";
        }
    }
}
