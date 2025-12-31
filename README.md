# OptimizationAssignment - Idle Tracker Application

This is a Spring Boot application with a JavaFX user interface that tracks system idle time. It utilizes a native C++ DLL to interact with the Windows API for accurate idle detection, with a fallback "Mock Mode" if the native library is unavailable.

## Features

- **System Idle Detection**: Uses a native C++ DLL to query Windows `GetLastInputInfo`.
- **JavaFX Dashboard**: Real-time display of application status and idle timers.
- **Resilient Architecture**: Automatically falls back to a simulated "Mock Mode" if the native DLL is missing or fails to load.
- **Spring Boot Integration**: leverages Spring's dependency injection and lifecycle management.

## Prerequisites

- **Java Development Kit (JDK)**: Version 21 or higher.
- **Maven**: For building the project.
- **C++ Compiler**: MinGW (`g++`) or Visual Studio (`cl.exe`) to compile the native library.
- **OS**: Windows (due to the usage of `user32.dll` and `GetLastInputInfo`).

## Setup and Build

### 1. Compile the Native Library

The application requires a native shared library named `idle_tracker.dll`. The source code is located in `native/idle.cpp`.

**Using MinGW (g++):**
Open a terminal in the project root and run:
```bash
g++ -shared -o idle_tracker.dll native/idle.cpp
```

**Using Visual Studio (cl.exe):**
```cmd
cl /LD native\idle.cpp /Fe:idle_tracker.dll /link user32.lib
```

> **Note:** Ensure required headers (`windows.h`) are available in your compiler's include path.

### 2. Build the Java Application

Use Maven to build the project:

```bash
mvn clean install
```

## Running the Application

You can run the application using the Maven Spring Boot plugin:

```bash
mvn spring-boot:run
```

Or run the compiled JAR file from the `target` directory:

```bash
java -jar target/OptimizationAssigment-0.0.1-SNAPSHOT.jar
```

### Library Loading Note
The application uses JNA to load `idle_tracker.dll`. Ensure the DLL is in the project root directory (where you run the command from) or in a path included in the system `PATH` environment variable.

## Troubleshooting

- **"DLL not found or failed to load"**: 
  - Ensure `idle_tracker.dll` exists in the working directory.
  - The application will automatically switch to **MOCK mode**, simulating idle events for testing purposes.
  
- **Compilation Errors**:
  - Verify your JDK version is 21+.
  - Verify Maven is installed and configured correctly.
