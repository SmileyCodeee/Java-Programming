# Java Programming

A collection of Java programs covering core Java concepts, Object-Oriented Programming (OOP), Swing GUI development, event handling, and other Java fundamentals.

This repository serves as my Java learning and practice space, where I implement programs to strengthen my understanding of programming concepts.

## 📁 Project Structure

```text
Java/
│
├── src/                              # Java source files
│   │
│   ├── basic/                        # Basic Java programs
│   │
│   ├── oops/                         # Object-Oriented Programming
│   │   └── inheritance/              # Inheritance programs
│   │
│   ├── practicals/                   # Java practical programs
│   │
│   ├── arrays/                       # Array programs
│   │
│   ├── strings/                      # String manipulation
│   │
│   ├── exception_handling/           # Exception handling
│   │
│   └── swing/                        # Java Swing GUI programs
│
├── out/                              # Compiled .class files
│
├── .gitignore                        # Git ignored files
└── README.md                         # Project documentation
```

## 🛠️ Requirements

- Java Development Kit (JDK 21 or later)
- Git
- Visual Studio Code (optional)

Check your Java installation:

```bash
java --version
javac --version
```

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone <repository-url>
```

### 2. Navigate to the project directory

```bash
cd Java
```

### 3. Create the output directory

```bash
mkdir -p out
```

## 💻 Compiling and Running Java Programs

This project follows a separate source and compiled-file structure.

- `src/` stores `.java` source files.
- `out/` stores compiled `.class` files.

### Compile a Java program

General syntax:

```bash
javac -d out src/package_name/Filename.java
```

Example:

```bash
javac -d out src/practicals/MyFrame.java
```

### Run a Java program

General syntax:

```bash
java -cp out package_name.ClassName
```

Example:

```bash
java -cp out practicals.MyFrame
```

### Example: OOP Inheritance

Compile:

```bash
javac -d out src/oops/inheritance/Inheritance.java
```

Run:

```bash
java -cp out oops.inheritance.Inheritance
```

**Note:** The package declaration inside a Java file must match its directory structure.

For example:

```java
package practicals;
```

The corresponding source file should be located inside:

```text
src/practicals/
```

## ⚙️ Compiling Multiple Java Files

To compile all Java source files together:

```bash
javac -d out $(find src -name "*.java")
```

This compiles all Java files while maintaining their package structure inside `out/`.

## 🧹 Git Commands

### Check repository status

```bash
git status
```

### Add changes

```bash
git add .
```

### Commit changes

```bash
git commit -m "Your commit message"
```

### Push changes to GitHub

```bash
git push
```

### Pull the latest changes

```bash
git pull
```

### View commit history

```bash
git log --oneline
```

### Create a new branch

```bash
git switch -c branch-name
```

### Switch branches

```bash
git switch main
```

## 🚫 Git Ignore

The `.gitignore` file prevents unnecessary files from being uploaded to GitHub.

```gitignore
# Compiled Java files
*.class

# Build output directories
out/
bin/
build/
target/

# IDE configuration
.idea/
.vscode/
*.iml

# OS files
.DS_Store
Thumbs.db
```

Compiled `.class` files are generated locally and are not required in the GitHub repository.

## 📚 Topics Covered

- Java Fundamentals
- Data Types and Variables
- Conditional Statements and Loops
- Arrays and Strings
- Object-Oriented Programming
  - Classes and Objects
  - Constructors
  - Inheritance
  - Polymorphism
  - Abstraction
  - Encapsulation
  - Interfaces
- Exception Handling
- Java Packages
- Java Swing
- GUI Development
- Event Handling
- Layout Managers
- JDBC and Database Connectivity

## 🎯 Purpose

The main purpose of this repository is to:

- Practice Java programming.
- Understand Object-Oriented Programming concepts.
- Develop GUI-based applications using Swing.
- Improve problem-solving and coding skills.
- Maintain a collection of Java practical programs.

---

*Learning Java, one program at a time.*
