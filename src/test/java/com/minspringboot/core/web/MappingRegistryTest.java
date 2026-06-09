package com.minspringboot.core.web;

import com.minspringboot.core.annotation.RequestMapping;
import com.minspringboot.core.annotation.RestController;
import com.minspringboot.core.beans.BeanDefinition;
import com.minspringboot.core.beans.DefaultBeanFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MappingRegistryTest {

    @Test
    public void testMappingRegistration() {
        DefaultBeanFactory factory = new DefaultBeanFactory();
        factory.registerBeanDefinition(TestController.class, new BeanDefinition(TestController.class));
        // Manually trigger getBean to put it in singletonObjects for MappingRegistry to find it
        factory.getBean(TestController.class);

        MappingRegistry registry = new MappingRegistry();
        registry.register(factory);

        HandlerMethod handler = registry.getHandler("/test/hello");
        assertNotNull(handler);
        assertEquals("hello", handler.getMethod().getName());
    }

    @RestController
    @RequestMapping("/test")
    static class TestController {
        @RequestMapping("/hello")
        public String hello() {
            return "world";
        }
    }
}
