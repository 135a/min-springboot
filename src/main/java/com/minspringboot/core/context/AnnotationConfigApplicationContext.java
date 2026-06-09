package com.minspringboot.core.context;

import com.minspringboot.core.annotation.Component;
import com.minspringboot.core.annotation.RestController;
import com.minspringboot.core.beans.BeanDefinition;
import com.minspringboot.core.beans.DefaultBeanFactory;
import com.minspringboot.core.util.ClassScanner;
import com.minspringboot.core.web.HttpServerWrapper;
import com.minspringboot.core.web.MappingRegistry;

import java.util.Set;

/**
 * Standalone application context, accepting component classes as input.
 */
public class AnnotationConfigApplicationContext extends DefaultBeanFactory implements ApplicationContext {

    private final MappingRegistry mappingRegistry = new MappingRegistry();

    public AnnotationConfigApplicationContext(String basePackage) {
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

    private void startWebServer() {
        try {
            HttpServerWrapper serverWrapper = new HttpServerWrapper(mappingRegistry);
            serverWrapper.start(8080);
        } catch (Exception e) {
            throw new RuntimeException("Failed to start embedded web server", e);
        }
    }
}
