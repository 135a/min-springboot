package com.minspringboot.core.beans;

/**
 * The root interface for accessing a bean container.
 */
public interface BeanFactory {
    /**
     * Return an instance, which may be shared or independent, of the specified bean.
     * @param clazz type the bean must match; can be an interface or superclass
     * @return an instance of the bean
     */
    <T> T getBean(Class<T> clazz);
}
