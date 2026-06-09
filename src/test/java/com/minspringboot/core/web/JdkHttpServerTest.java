package com.minspringboot.core.web;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class JdkHttpServerTest {

    @Test
    public void testServerStartAndStop() {
        MappingRegistry registry = new MappingRegistry();
        JdkHttpServer server = new JdkHttpServer(0, registry); // 0 means random port
        
        server.start();
        assertTrue(server.getPort() > 0);
        
        server.stop();
    }
}
