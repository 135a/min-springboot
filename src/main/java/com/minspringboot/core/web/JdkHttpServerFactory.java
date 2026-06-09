package com.minspringboot.core.web;

/**
 * {@link WebServerFactory} for creating {@link JdkHttpServer}.
 */
public class JdkHttpServerFactory implements WebServerFactory {

    private final int port;
    private final MappingRegistry mappingRegistry;

    public JdkHttpServerFactory(int port, MappingRegistry mappingRegistry) {
        this.port = port;
        this.mappingRegistry = mappingRegistry;
    }

    @Override
    public WebServer getWebServer() {
        return new JdkHttpServer(port, mappingRegistry);
    }
}
