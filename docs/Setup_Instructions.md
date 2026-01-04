# MediTrack Setup Instructions

## 1. Prerequisites
- **Java Development Kit (JDK)**: Version 17 or higher.
- **Git**: For version control.
- **Text Editor/IDE**: VS Code, IntelliJ IDEA, or Eclipse.

## 2. Installing Java (JDK)

### macOS
1. Open Terminal.
2. Install using Homebrew (recommended):
   ```bash
   brew install openjdk@17
   ```
3. Verify installation:
   ```bash
   java -version
   javac -version
   ```

### Windows
1. Download JDK 17 installer from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [Adoptium](https://adoptium.net/).
2. Run the installer.
3. Add Java to environment variables (PATH).
4. Verify in Command Prompt: `java -version`.

## 3. Setting up the Project
1. Clone the repository (or unzip the project folder).
   ```bash
   git clone <repo-url>
   cd meditrack
   ```
2. The project structure is organized as follows:
   ```
   src/
     com/airtribe/meditrack/
       entity/
       service/
       util/
       ...
   docs/
   ```

## 4. Compiling and Running
1. Navigate to the project root directory.
2. Compile the source code:
   ```bash
   javac -d bin -sourcepath src src/com/airtribe/meditrack/Main.java
   ```
3. Run the application:
   ```bash
   java -cp bin com.airtribe.meditrack.Main
   ```
   - To load persisted data (if available):
     ```bash
     java -cp bin com.airtribe.meditrack.Main --loadData
     ```

## 5. Troubleshooting
- **"Class not found"**: Ensure you are running from the root directory and the classpath (`-cp bin`) is correct.
- **"javac not recognized"**: Ensure JDK bin directory is in your system PATH.
