# Contributing to Omnesight Java SDK

## Development Setup

Requirements:
- JDK 17 or higher
- Apache Maven 3.8+ (or Gradle 8+)

### Building and Testing

```bash
mvn clean verify
```

### Guidelines

- Use Java 17 records and standard language features.
- Avoid introducing heavy third-party dependencies.
- All public methods must maintain backward compatibility within minor versions.
