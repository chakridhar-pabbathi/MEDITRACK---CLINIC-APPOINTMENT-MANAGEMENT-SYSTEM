# MediTrack - Clinic & Appointment Management System

## Overview
MediTrack is a Java-based console application designed to manage clinic operations, including doctors, patients, appointments, and billing. It serves as a comprehensive demonstration of Core and Advanced Java Object-Oriented Programming (OOP) principles.

## Features
*   **Core OOP**: Demonstrates Encapsulation, Inheritance, and Polymorphism through a hierarchy of MedicalEntity, Person, Doctor, and Patient classes.
*   **Advanced OOP**: Implements Deep Copy (Cloning) for Patients and Immutability for Bill summaries. Uses a Singleton pattern for ID generation.
*   **Data Persistence**: Saves and loads Doctors, Patients, and Appointments using CSV files, ensuring data remains available between restarts.
*   **Analytics**: Utilizes Java Streams to generate reports such as doctor details by specialization and appointment counts.
*   **Validation**: Robust data validation for inputs like age, email, and phone numbers.

## Project Structure
The source code is organized into the following packages:
*   `com.airtribe.meditrack.constants`: Enums and constant values.
*   `com.airtribe.meditrack.entity`: Data models (Doctor, Patient, Appointment, etc.).
*   `com.airtribe.meditrack.exception`: Custom exception classes.
*   `com.airtribe.meditrack.interfaces`: Interfaces for search and payment logic.
*   `com.airtribe.meditrack.service`: Business logic and data management.
*   `com.airtribe.meditrack.util`: Utility classes for I/O, validation, and ID generation.
*   `com.airtribe.meditrack.Main`: The main entry point and console user interface.

## Prerequisites
*   Java Development Kit (JDK) 17 or higher.

## How to Run

### 1. Compilation
Navigate to the project root directory and compile the source code:
```bash
javac -d bin -sourcepath src src/com/airtribe/meditrack/Main.java src/com/airtribe/meditrack/test/TestRunner.java
```

### 2. Execution
Run the application using the following command:
```bash
java -cp bin com.airtribe.meditrack.Main
```

### 3. Load Persistent Data
To start the application and load previously saved data from CSV files:
```bash
java -cp bin com.airtribe.meditrack.Main --loadData
```

### 4. Run Tests
To execute the manual test runner for validation and deep copy checks:
```bash
java -cp bin com.airtribe.meditrack.test.TestRunner
```

## Documentation
Additional documentation can be found in the `docs` directory:
*   `Setup_Instructions.md`: Detailed setup guide.
*   `JVM_Report.md`: Overview of JVM internals.

Submission branch created for Airtribe evaluation.
