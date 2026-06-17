# Library Management System

A Java Swing application for managing library books and users with file-based persistence.

## Features
- **Modern Dark UI**: Deep indigo/violet theme with custom styled components, rounded cards, and smooth interactions.
- **Dashboard**: Quick statistics showing total books, available books, issued books, and registered members.
- **Book Catalog**: Add new books, search/filter books by title, author, or genre, and remove books.
- **Member Management**: Register and manage library users.
- **Issue System**: Easily issue books to users with validation (max 3 books per user).
- **Return System**: Return books and automatically update catalog status.
- **File Persistence**: All books and users data are automatically saved to files (`data/books.dat` and `data/users.dat`) via serialization.

## How to Run

### Command Line
Navigate to the project directory and run:

1. Compile the code:
   ```bash
   javac -d bin src/*.java
   ```

2. Run the application:
   ```bash
   java -cp bin Main
   ```

## Project Structure
- `src/Main.java`: App entry point.
- `src/LibraryGUI.java`: Swing GUI with custom dashboard, sidebar, and panels.
- `src/Library.java`: Core library business logic.
- `src/Book.java`: Book data model.
- `src/User.java`: User data model.
- `src/FileManager.java`: File input/output handler for data serialization.
