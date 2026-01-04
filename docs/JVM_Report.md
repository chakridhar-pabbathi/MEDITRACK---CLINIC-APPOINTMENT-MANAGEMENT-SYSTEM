# JVM Internals Report

## 1. Class Loader Subsystem
The Class Loader is responsible for loading class files (.class) from the file system or network into the JVM memory. It follows three main steps:
1.  **Loading**: Reads the binary data of the class and creates the corresponding Class object.
2.  **Linking**:
    *   **Verification**: Ensures correctness of the bytecode.
    *   **Preparation**: Allocates memory for static variables.
    *   **Resolution**: Replaces symbolic references with direct references.
3.  **Initialization**: Executes static blocks and assigns initial values to static variables.

## 2. Runtime Data Areas
The JVM memory is divided into several areas:
*   **Method Area**: Stores class structures, constants, static variables, and compiled code. Shared among all threads.
*   **Heap**: The runtime data area from which memory for all class instances and arrays is allocated. This is where Garbage Collection takes place. Shared among threads.
*   **Java Stack**: Stores local variables, partial results, and plays a part in method invocation and return. Thread-private. creates a stack frame for every method call.
*   **PC Register**: Contains the address of the Java virtual machine instruction currently being executed. Thread-private.
*   **Native Method Stack**: Used for native methods (written in C/C++).

## 3. Execution Engine
The Execution Engine executes the bytecode contained in the loaded classes.
*   **Interpreter**: Reads and executes bytecode instructions one by one. Fast to start, but slower execution for repeated code.
*   **JIT (Just-In-Time) Compiler**: Compiles hot (frequently executed) bytecode sequences into native machine code for faster execution.
*   **Garbage Collector**: Automatically manages memory by reclaiming memory used by objects that are no longer reachable.

## 4. JIT Compiler vs Interpreter
| Feature | Interpreter | JIT Compiler |
| :--- | :--- | :--- |
| **Execution** | Line-by-line interpretation. | Compiles blocks of bytecode to native code. |
| **Speed** | Slower for complex/repeated code. | Much faster for active/repeated code. |
| **Startup** | Fast startup (no compilation delay). | Slower startup (compilation overhead). |
| **Usage** | Used for code that runs only once. | Used for "hot" code paths. |

## 5. "Write Once, Run Anywhere" (WORA)
This principle is the cornerstone of Java.
*   **Source Code (.java)** is compiled by `javac` into **Bytecode (.class)**.
*   Bytecode is a platform-independent intermediate representation.
*   The **JVM (Java Virtual Machine)** is platform-specific. There is a JVM for Windows, macOS, Linux, etc.
*   The JVM translates the platform-independent bytecode into platform-specific machine code at runtime.
*   Therefore, a Java program compiled on Windows can run on macOS without recompilation, provided a compatible JVM is installed.
