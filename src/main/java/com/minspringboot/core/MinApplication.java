package com.minspringboot.core;

import com.minspringboot.core.context.AnnotationConfigApplicationContext;
import com.minspringboot.core.context.ApplicationContext;

/**
 * Static helper class for bootstrapping a Min-SpringBoot application.
 */
public class MinApplication {

    /**
     * Run the application with the specified primary source class.
     * @param primarySource the primary source class (usually the one with @MinSpringBootApplication)
     * @return the initialized ApplicationContext
     */
    public static ApplicationContext run(Class<?> primarySource) {
        System.out.println("Starting MinApplication...");
        // Log basic info
        return new AnnotationConfigApplicationContext(primarySource);
    }
}
