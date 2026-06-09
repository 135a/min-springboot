package com.minspringboot.core.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * A convenience annotation that is itself annotated with {@link Component @Component}.
 * Types that carry this annotation are treated as controllers where
 * {@link RequestMapping @RequestMapping} methods assume response body by default.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Component
public @interface RestController {
    String value() default "";
}
