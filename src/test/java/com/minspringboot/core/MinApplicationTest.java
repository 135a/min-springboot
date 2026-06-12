package com.minspringboot.core;

import com.minspringboot.core.annotation.MinSpringBootApplication;
import com.minspringboot.core.annotation.RestController;
import com.minspringboot.core.annotation.RequestMapping;
import com.minspringboot.core.context.ApplicationContext;
import org.junit.jupiter.api.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;

public class MinApplicationTest {

    @Test
    public void testBootstrapping() throws Exception {
        try (ApplicationContext context = MinApplication.run(TestApp.class)) {
            assertNotNull(context);
            
            // Verify path inference by checking if a component in this package is registered
            TestController controller = context.getBean(TestController.class);
            assertNotNull(controller);

            // Verify web server is running
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/boot-test"))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            assertEquals(200, response.statusCode());
            assertEquals("bootstrapped", response.body());
        }
    }

    @MinSpringBootApplication
    static class TestApp {
    }

    @RestController
    public static class TestController {
        @RequestMapping("/boot-test")
        public String test() {
            return "bootstrapped";
        }
    }
}
