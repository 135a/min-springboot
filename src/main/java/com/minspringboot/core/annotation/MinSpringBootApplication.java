package com.minspringboot.core.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Indicates a configuration class that declares one or more {@link Component @Component}
 * scan and is also the primary entry point for a Min-SpringBoot application.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface MinSpringBootApplication {
}
