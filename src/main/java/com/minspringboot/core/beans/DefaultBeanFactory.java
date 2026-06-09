package com.minspringboot.core.beans;

import java.lang.reflect.Constructor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Default implementation of the {@link BeanFactory} interface.
 */
public class DefaultBeanFactory implements BeanFactory {

    private final Map<Class<?>, BeanDefinition> beanDefinitionMap = new ConcurrentHashMap<>();
    private final Map<Class<?>, Object> singletonObjects = new ConcurrentHashMap<>();

    public void registerBeanDefinition(Class<?> clazz, BeanDefinition beanDefinition) {
        beanDefinitionMap.put(clazz, beanDefinition);
    }

    public Map<Class<?>, BeanDefinition> getBeanDefinitionMap() {
        return beanDefinitionMap;
    }

    public Map<Class<?>, Object> getSingletonObjects() {
        return singletonObjects;
    }

    @Override
    public <T> T getBean(Class<T> clazz) {
        Object bean = singletonObjects.get(clazz);
        if (bean != null) {
            return clazz.cast(bean);
        }

        BeanDefinition beanDefinition = beanDefinitionMap.get(clazz);
        if (beanDefinition == null) {
            throw new RuntimeException("No bean named " + clazz.getName() + " is defined");
        }

        return clazz.cast(createBean(beanDefinition));
    }

    private Object createBean(BeanDefinition beanDefinition) {
        Class<?> clazz = beanDefinition.getBeanClass();
        try {
            Constructor<?> constructor = clazz.getDeclaredConstructor();
            constructor.setAccessible(true);
            Object bean = constructor.newInstance();
            
            // Handle circular dependencies by exposing the early singleton
            singletonObjects.put(clazz, bean);
            
            // Populate bean with dependencies
            populateBean(bean);
            
            return bean;
        } catch (Exception e) {
            throw new RuntimeException("Failed to instantiate bean: " + clazz.getName(), e);
        }
    }

    private void populateBean(Object bean) {
        Class<?> clazz = bean.getClass();
        for (java.lang.reflect.Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(com.minspringboot.core.annotation.Autowired.class)) {
                Class<?> fieldType = field.getType();
                Object dependency = getBean(fieldType);
                try {
                    field.setAccessible(true);
                    field.set(bean, dependency);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Failed to inject dependency into field: " + field.getName(), e);
                }
            }
        }
    }
}
