# Min-SpringBoot

A lightweight, educational implementation of core Spring Boot features, designed to demonstrate the internal workings of an IoC container, MVC framework, and embedded web server.

## 🚀 Features

- **IoC Container**: Automatic bean management and dependency injection using `@Autowired`.
- **Annotation-Driven**: Support for standard Spring-like annotations such as `@Component`, `@RestController`, `@RequestMapping`, `@GetMapping`, and `@PostMapping`.
- **Simplified Bootstrapping**: Start your application with a single line using `MinApplication.run(App.class)` and the `@MinSpringBootApplication` annotation.
- **Embedded Web Server**: Built-in integration with the JDK HTTP Server for zero-dependency web application deployment.
- **Component Scanning**: Automatic package-based component discovery.

## 📦 Project Structure

```text
src/
├── main/java/com/minspringboot/core/
│   ├── annotation/        # Core annotations (@Component, @RestController, etc.)
│   ├── beans/             # Bean definitions and BeanFactory implementation
│   ├── context/           # ApplicationContext and lifecycle management
│   ├── util/              # Class scanning and reflection utilities
│   └── web/               # DispatcherHandler and embedded server integration
└── test/java/com/minspringboot/core/
    └── ...                # Unit and integration tests
```

## 🛠️ Getting Started

### Prerequisites
- JDK 11 or higher
- Maven (optional, but recommended for build management)

### Basic Usage

1. **Create your application class**:
```java
@MinSpringBootApplication
public class MyApplication {
    public static void main(String[] args) {
        MinApplication.run(MyApplication.class);
    }
}
```

2. **Add a controller**:
```java
@RestController
public class HelloController {
    @RequestMapping("/hello")
    public String hello() {
        return "Hello from Min-SpringBoot!";
    }
}
```

3. **Run**:
Execute the `main` method. The application will start on port `8080` by default.

## 🧪 Testing

The project includes a suite of tests to verify the core functionality:
- `MinApplicationTest`: Verifies the bootstrapping process and end-to-end MVC flow.
- `MvcIntegrationTest`: Tests controller mapping and HTTP response handling.
- `JdkHttpServerTest`: Validates the embedded server's basic operations.

## ⚖️ License

MIT License
