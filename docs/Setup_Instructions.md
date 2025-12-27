# Setup Instructions

This document explains how to set up the Java development environment for the LearnTrack project.

## JDK Version Used

- **JDK Version**: JDK 11 or higher (compatible with JDK 8+)
- **Recommended**: OpenJDK 17 LTS or Oracle JDK 17

## Installing Java (JDK)

### On Ubuntu/Debian Linux

```bash
# Update package index
sudo apt update

# Install OpenJDK 17
sudo apt install openjdk-17-jdk

# Verify installation
java -version
javac -version
```

### On Windows

1. Download JDK from [Oracle](https://www.oracle.com/java/technologies/downloads/) or [Adoptium](https://adoptium.net/)
2. Run the installer
3. Set JAVA_HOME environment variable:
   - Open System Properties → Environment Variables
   - Add new System Variable: `JAVA_HOME` = `C:\Program Files\Java\jdk-17`
   - Add to Path: `%JAVA_HOME%\bin`
4. Verify in Command Prompt:
   ```cmd
   java -version
   javac -version
   ```

### On macOS

```bash
# Using Homebrew
brew install openjdk@17

# Add to PATH
echo 'export PATH="/opt/homebrew/opt/openjdk@17/bin:$PATH"' >> ~/.zshrc
source ~/.zshrc

# Verify installation
java -version
javac -version
```

## Verifying the Installation

After installation, run these commands to verify:

```bash
# Check Java runtime version
java -version

# Expected output (example):
# openjdk version "17.0.1" 2021-10-19
# OpenJDK Runtime Environment (build 17.0.1+12-39)
# OpenJDK 64-Bit Server VM (build 17.0.1+12-39, mixed mode, sharing)

# Check Java compiler version
javac -version

# Expected output (example):
# javac 17.0.1
```

## Hello World Test

Create a file named `HelloWorld.java`:

```java
public class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

Compile and run:

```bash
# Compile
javac HelloWorld.java

# Run
java HelloWorld

# Output: Hello, World!
```

If you see "Hello, World!" printed, your Java environment is correctly set up.

## IDE Setup (Optional)

### IntelliJ IDEA
1. Download from [JetBrains](https://www.jetbrains.com/idea/download/)
2. Open the project folder
3. Configure Project SDK: File → Project Structure → SDKs → Add JDK

### VS Code
1. Install "Extension Pack for Java" extension
2. Open the project folder
3. VS Code will auto-detect Java files

### Eclipse
1. Download from [Eclipse](https://www.eclipse.org/downloads/)
2. Import project: File → Import → Existing Projects into Workspace
