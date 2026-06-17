import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Core library logic — manages books and users, handles issuing and returning.
 */
public class Library {
    private List<Book> books;
    private List<User> users;

    public Library() {
        // Load persisted data on startup
        this.books = FileManager.loadBooks();
        this.users = FileManager.loadUsers();
    }

    // ──────────── Book Operations ────────────

    /**
     * Adds a new book to the library.
     * @return true if added, false if book ID already exists
     */
    public boolean addBook(String bookId, String title, String author, String genre) {
        if (findBookById(bookId) != null) {
            return false;
        }
        books.add(new Book(bookId, title, author, genre));
        saveAll();
        return true;
    }

    /**
     * Removes a book from the library by ID.
     * @return true if removed, false if not found or currently issued
     */
    public boolean removeBook(String bookId) {
        Book book = findBookById(bookId);
        if (book == null) return false;
        if (!book.isAvailable()) return false;
        books.remove(book);
        saveAll();
        return true;
    }

    /**
     * Returns all books.
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    /**
     * Returns only available books.
     */
    public List<Book> getAvailableBooks() {
        return books.stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }

    /**
     * Returns only issued books.
     */
    public List<Book> getIssuedBooks() {
        return books.stream()
                .filter(b -> !b.isAvailable())
                .collect(Collectors.toList());
    }

    /**
     * Searches books by title or author (case-insensitive partial match).
     */
    public List<Book> searchBooks(String query) {
        String lowerQuery = query.toLowerCase();
        return books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(lowerQuery)
                        || b.getAuthor().toLowerCase().contains(lowerQuery)
                        || b.getGenre().toLowerCase().contains(lowerQuery))
                .collect(Collectors.toList());
    }

    /**
     * Finds a book by its ID.
     */
    public Book findBookById(String bookId) {
        return books.stream()
                .filter(b -> b.getBookId().equalsIgnoreCase(bookId))
                .findFirst()
                .orElse(null);
    }

    // ──────────── User Operations ────────────

    /**
     * Registers a new user.
     * @return true if added, false if user ID already exists
     */
    public boolean addUser(String userId, String name, String email, String phone) {
        if (findUserById(userId) != null) {
            return false;
        }
        users.add(new User(userId, name, email, phone));
        saveAll();
        return true;
    }

    /**
     * Removes a user by ID.
     * @return true if removed, false if not found or has borrowed books
     */
    public boolean removeUser(String userId) {
        User user = findUserById(userId);
        if (user == null) return false;
        if (user.getBorrowedCount() > 0) return false;
        users.remove(user);
        saveAll();
        return true;
    }

    /**
     * Returns all users.
     */
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }

    /**
     * Finds a user by their ID.
     */
    public User findUserById(String userId) {
        return users.stream()
                .filter(u -> u.getUserId().equalsIgnoreCase(userId))
                .findFirst()
                .orElse(null);
    }

    // ──────────── Issue / Return Operations ────────────

    /**
     * Issues a book to a user.
     * @return status message
     */
    public String issueBook(String bookId, String userId) {
        Book book = findBookById(bookId);
        if (book == null) return "Book not found.";
        if (!book.isAvailable()) return "Book is already issued to " + book.getIssuedTo() + ".";

        User user = findUserById(userId);
        if (user == null) return "User not found.";
        if (user.getBorrowedCount() >= 3) return "User has reached the maximum borrow limit (3 books).";

        book.issueBook(userId);
        user.borrowBook(bookId);
        saveAll();
        return "SUCCESS: \"" + book.getTitle() + "\" issued to " + user.getName() + ".";
    }

    /**
     * Returns a book from a user.
     * @return status message
     */
    public String returnBook(String bookId) {
        Book book = findBookById(bookId);
        if (book == null) return "Book not found.";
        if (book.isAvailable()) return "Book is not currently issued.";

        User user = findUserById(book.getIssuedTo());
        if (user != null) {
            user.returnBook(bookId);
        }

        String borrowerName = (user != null) ? user.getName() : "Unknown";
        book.returnBook();
        saveAll();
        return "SUCCESS: \"" + book.getTitle() + "\" returned by " + borrowerName + ".";
    }

    // ──────────── Statistics ────────────

    public int getTotalBooks() { return books.size(); }
    public int getAvailableCount() { return (int) books.stream().filter(Book::isAvailable).count(); }
    public int getIssuedCount() { return (int) books.stream().filter(b -> !b.isAvailable()).count(); }
    public int getTotalUsers() { return users.size(); }

    // ──────────── Persistence ────────────

    private void saveAll() {
        FileManager.saveBooks(books);
        FileManager.saveUsers(users);
    }
}
