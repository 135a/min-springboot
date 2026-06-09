package com.minspringboot.core.web;

import java.lang.reflect.Method;

/**
 * Represents a handler method, wrapping the controller instance and the method to invoke.
 */
public class HandlerMethod {
    private final Object bean;
    private final Method method;

    public HandlerMethod(Object bean, Method method) {
        this.bean = bean;
        this.method = method;
    }

    public Object getBean() {
        return bean;
    }

    public Method getMethod() {
        return method;
    }
}
