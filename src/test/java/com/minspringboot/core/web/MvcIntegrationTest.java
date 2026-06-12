package com.minspringboot.core.web;

import com.minspringboot.core.annotation.RequestMapping;
import com.minspringboot.core.annotation.RestController;
import com.minspringboot.core.context.AnnotationConfigApplicationContext;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MvcIntegrationTest {

    @Test
    public void testEndToEndMvc() throws Exception {
        // This will start the server on 8080 because TestController is in this package (or subpackage if we specify)
        // We'll just scan the current package
        try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext("com.minspringboot.core.web")) {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/greet"))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            assertEquals(200, response.statusCode());
            assertEquals("Hello from Min-MVC!", response.body());
        }
    }

    @RestController
    public static class TestController {
        @RequestMapping("/greet")
        public String greet() {
            return "Hello from Min-MVC!";
        }
    }
}
