# Library Management Tool

A simple console-based Java application for managing a library's book collection. This tool allows users to perform basic CRUD operations and search for books using a categorized system.

## Features

- **Add Books**: Register new books with details like title, author, publication year, category, and a unique book code.
- **View Collection**: Display a complete list of all books in the library.
- **Search**: Find books by title, author, or category.
- **Update**: Modify the details of existing books.
- **Delete**: Remove books from the system by title.
- **Filter by Category**: List books belonging to specific Dewey Decimal-inspired categories.

## Category System

The tool uses a numerical code system to categorize books:

| Code | Category |
| :--- | :--- |
| **000** | Computer Science & Information |
| **100** | Philosophy & Psychology |
| **200** | Religion |
| **300** | Social Sciences |
| **400** | Language |
| **500** | Science |
| **600** | Technology & Applied Science |
| **700** | Arts & Recreation |
| **800** | Literature |
| **900** | History & Geography |
| **1000**| Others |

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 17 or higher.

### Running the Application

1.  Navigate to the `src` directory.
2.  Compile the source files:
    ```bash
    javac Main.java Book.java Library.java
    ```
3.  Run the application:
    ```bash
    java Main
    ```

## Project Structure

- `src/Book.java`: Represents the book entity.
- `src/Library.java`: Handles the collection logic and operations.
- `src/Main.java`: The entry point and user interface for the application.
