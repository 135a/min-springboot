package com.minspringboot.core.web;

import com.minspringboot.core.annotation.RequestMapping;
import com.minspringboot.core.annotation.RestController;
import com.minspringboot.core.beans.BeanFactory;
import com.minspringboot.core.beans.DefaultBeanFactory;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/**
 * Registry for mapping request paths to handler methods.
 */
public class MappingRegistry {
    private final Map<String, HandlerMethod> mappings = new HashMap<>();

    public void register(DefaultBeanFactory factory) {
        for (Object bean : factory.getSingletonObjects().values()) {
            Class<?> clazz = bean.getClass();
            if (clazz.isAnnotationPresent(RestController.class) || clazz.isAnnotationPresent(RequestMapping.class)) {
                String baseUrl = "";
                if (clazz.isAnnotationPresent(RequestMapping.class)) {
                    baseUrl = clazz.getAnnotation(RequestMapping.class).value();
                }
                
                for (Method method : clazz.getDeclaredMethods()) {
                    if (method.isAnnotationPresent(RequestMapping.class)) {
                        RequestMapping mapping = method.getAnnotation(RequestMapping.class);
                        String url = baseUrl + mapping.value();
                        registerHandler(url, new HandlerMethod(bean, method));
                    }
                }
            }
        }
    }

    public void registerHandler(String path, HandlerMethod handlerMethod) {
        mappings.put(path, handlerMethod);
    }

    public HandlerMethod getHandler(String path) {
        return mappings.get(path);
    }

    public Map<String, HandlerMethod> getMappings() {
        return mappings;
    }
}
