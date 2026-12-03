# Simple-Library-Management-System
CS year 1 project.  Add book, retrieve, borrow, etc

# Library Management System

## Course
CSC 1102: Structured and Object-Oriented Programming Practical Exam Project

## Project description
The Library Management System is a simple Java desktop application built with Java Swing. It helps a librarian manage a small collection of books. The user can add books, view all books, search for a book, borrow a book, return a book and remove a book.

The program stores books in an array while it is running. It does not require a database.

## Main features
1. Add a book using its ID, title and author.
2. View all books and see whether each is available or borrowed.
3. Search for a book using its ID.
4. Borrow an available book.
5. Return a borrowed book.
6. Remove a book that is not currently borrowed.
7. Clear the input fields.

## Classes used

### 1. Book
Represents one book. It has private attributes for book ID, title, author and borrowing status. Its constructor sets the book details. Getters provide access to details, while methods update borrowing status.

### 2. LibraryManager
Manages the collection of books using a `Book[]` array. It contains methods to add, search, borrow, return and remove books. It also prevents duplicate book IDs.

### 3. LibraryManagementSystem
Creates the Swing graphical user interface. It displays input fields, buttons and an output area. It listens for button clicks and calls the appropriate methods in `LibraryManager`.

## How the classes interact
The user enters a book's details in the GUI. The GUI creates a `Book` object and passes it to `LibraryManager`. The manager stores the object in its array. When the user searches, borrows, returns or removes a book, the GUI asks the manager to perform the operation and displays the result.

## OOP and programming concepts demonstrated
- Classes and objects
- Constructors
- Encapsulation using private attributes
- Getters and setters
- Arrays of objects
- `if/else` conditional statements
- `for` loops
- `switch` statement
- Java Swing GUI
- Event handling with `ActionListener`

## How we had to compile and run
We Installed a Java Development Kit (JDK), then opened a terminal in the folder containing `LibraryManagementSystem.java`.

Compile:
```bash
javac LibraryManagementSystem.java
```

Run:
```bash
java LibraryManagementSystem
```

All three classes are in one Java file to keep the project simple for us.

- GitHub repository link: https://github.com/jacobtechtrailblazer

## Limitations
Book records are stored in memory only. They are cleared when the application is closed. This is acceptable for the assignment because a database is not required.
