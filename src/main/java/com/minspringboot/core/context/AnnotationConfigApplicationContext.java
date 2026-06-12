package com.minspringboot.core.context;

import com.minspringboot.core.annotation.Component;
import com.minspringboot.core.annotation.RestController;
import com.minspringboot.core.beans.BeanDefinition;
import com.minspringboot.core.beans.DefaultBeanFactory;
import com.minspringboot.core.util.ClassScanner;
import com.minspringboot.core.web.JdkHttpServerFactory;
import com.minspringboot.core.web.MappingRegistry;
import com.minspringboot.core.web.WebServer;
import com.minspringboot.core.web.WebServerFactory;

import java.util.Set;

/**
 * Standalone application context, accepting component classes as input.
 */
public class AnnotationConfigApplicationContext extends DefaultBeanFactory implements ApplicationContext {

    private final MappingRegistry mappingRegistry = new MappingRegistry();
    private WebServer webServer;

    public AnnotationConfigApplicationContext(String basePackage) {
        scan(basePackage);
        refresh();
    }

    public AnnotationConfigApplicationContext(Class<?> configurationClass) {
        // Register the config class itself
        registerBeanDefinition(configurationClass, new BeanDefinition(configurationClass));
        
        // Infer package from config class
        String basePackage = configurationClass.getPackage().getName();
        scan(basePackage);
        refresh();
    }

    private void scan(String basePackage) {
        ClassScanner scanner = new ClassScanner();
        Set<Class<?>> classes = scanner.scan(basePackage);
        for (Class<?> clazz : classes) {
            if (clazz.isAnnotationPresent(Component.class) || clazz.isAnnotationPresent(RestController.class)) {
                registerBeanDefinition(clazz, new BeanDefinition(clazz));
            }
        }
    }

    private void refresh() {
        // Instantiate all singletons
        for (Class<?> clazz : getBeanDefinitionMap().keySet()) {
            getBean(clazz);
        }
        
        // Setup web environment if controllers are present
        mappingRegistry.register(this);
        if (!mappingRegistry.getMappings().isEmpty()) {
            startWebServer();
        }
    }

    @Override
    public void close() {
        if (this.webServer != null) {
            this.webServer.stop();
        }
    }

    private void startWebServer() {
        WebServerFactory serverFactory = new JdkHttpServerFactory(8080, mappingRegistry);
        this.webServer = serverFactory.getWebServer();
        this.webServer.start();
        
        // Add shutdown hook
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (this.webServer != null) {
                this.webServer.stop();
            }
        }));
    }
}
