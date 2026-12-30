# 📚 Library Management System

A simple **Library Management System** developed using Java, demonstrating Object-Oriented Programming (OOP) concepts and important Software Design Patterns.

## 🚀 Project Overview

This project demonstrates how different design patterns can be implemented in a Library Management System to make the code more modular, reusable, and maintainable.

It uses Java to manage library items and notify users when new books are added.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **IDE:** Visual Studio Code
- **Concepts:** Object-Oriented Programming
- **Data Structure:** ArrayList

## ✨ Design Patterns Implemented

### 1. Iterator Pattern
- Used to traverse the collection of library items.
- Provides methods like `hasNext()` and `next()`.

### 2. Observer Pattern
- Used to notify registered users whenever a new book is added to the library.
- Implements an Observer interface with an `update()` method.

### 3. Decorator Pattern
- Used to add additional functionality to existing library items.
- The `PremiumItem` class adds premium access functionality without modifying the original item.

## 📂 Project Structure

```text
Library-Management-System/
│
├── LibraryManagement.java
└── README.md
```

## ⚙️ How to Run the Project

**Step 1:** Clone the repository.

```bash
git clone https://github.com/YOUR-USERNAME/Library-Management-System.git
```

**Step 2:** Navigate to the project directory.

```bash
cd Library-Management-System
```

**Step 3:** Compile the Java file.

```bash
javac LibraryManagement.java
```

**Step 4:** Run the program.

```bash
java Main
```

## 💻 Sample Output

```text
Notification: New book added: Java Programming

Java Programming
Premium Access Enabled

Java Programming
```

## 📖 Learning Outcomes

- Understanding Object-Oriented Programming concepts.
- Learning practical applications of Java.
- Implementing Iterator, Observer, and Decorator Design Patterns.
- Understanding code reusability and modularity.

## 👩‍💻 Author

**Kousiki Baral**

B.Tech – Computer Science and Engineering

## ⭐ Acknowledgement

This project was developed as part of learning Java, Object-Oriented Programming, and Software Design Patterns.

If you find this project useful, feel free to ⭐ the repository!
