package com.minspringboot.core.context;

import com.minspringboot.core.beans.BeanFactory;

/**
 * Central interface to provide configuration for an application.
 * This is read-only while the application is running.
 */
public interface ApplicationContext extends BeanFactory, AutoCloseable {
    @Override
    void close();
}
