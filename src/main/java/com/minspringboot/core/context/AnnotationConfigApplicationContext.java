package com.minspringboot.core.context;

import com.minspringboot.core.annotation.Component;
import com.minspringboot.core.beans.BeanDefinition;
import com.minspringboot.core.beans.DefaultBeanFactory;
import com.minspringboot.core.util.ClassScanner;

import java.util.Set;

/**
 * Standalone application context, accepting component classes as input.
 */
public class AnnotationConfigApplicationContext extends DefaultBeanFactory implements ApplicationContext {

    public AnnotationConfigApplicationContext(String basePackage) {
        scan(basePackage);
        refresh();
    }

    private void scan(String basePackage) {
        ClassScanner scanner = new ClassScanner();
        Set<Class<?>> classes = scanner.scan(basePackage);
        for (Class<?> clazz : classes) {
            if (clazz.isAnnotationPresent(Component.class)) {
                registerBeanDefinition(clazz, new BeanDefinition(clazz));
            }
        }
    }

    private void refresh() {
        for (Class<?> clazz : getBeanDefinitionMap().keySet()) {
            getBean(clazz);
        }
    }
}
