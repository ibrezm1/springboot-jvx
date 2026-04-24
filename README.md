# Spring Boot JVX Mapping

This project demonstrates how to map custom file extensions (like `.jvx`) to standard MIME types (like `application/javascript`) in a Spring Boot 4 application using a custom Filter.

## Features
- Custom `.jvx` to `.js` mapping.
- Static resource serving from a custom directory (`/custom/**`).
- Full test coverage with MockMvc and Jacoco.
- ES Module support for custom extensions.

## Running the App
```bash
./gradlew bootRun
```

## Testing
```bash
./gradlew test
```
