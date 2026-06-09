package com.minspringboot.core.util;

import java.io.File;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;

/**
 * Utility for scanning classes in a given package.
 */
public class ClassScanner {

    /**
     * Scans all classes in the specified base package.
     * @param basePackage the base package to scan
     * @return a set of all discovered class names
     */
    public Set<Class<?>> scan(String basePackage) {
        Set<Class<?>> classes = new HashSet<>();
        String packagePath = basePackage.replace('.', '/');
        try {
            ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
            URL url = classLoader.getResource(packagePath);
            if (url != null && url.getProtocol().equals("file")) {
                String filePath = URLDecoder.decode(url.getFile(), StandardCharsets.UTF_8.name());
                scanDirectory(new File(filePath), basePackage, classes);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to scan package: " + basePackage, e);
        }
        return classes;
    }

    private void scanDirectory(File directory, String packageName, Set<Class<?>> classes) throws ClassNotFoundException {
        if (!directory.exists()) {
            return;
        }
        File[] files = directory.listFiles();
        if (files == null) {
            return;
        }
        for (File file : files) {
            if (file.isDirectory()) {
                scanDirectory(file, packageName + "." + file.getName(), classes);
            } else if (file.getName().endsWith(".class")) {
                String className = packageName + "." + file.getName().substring(0, file.getName().length() - 6);
                classes.add(Class.forName(className));
            }
        }
    }
}
