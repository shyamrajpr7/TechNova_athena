import java.io.Serializable;

/**
 * Represents a Book in the Library Management System.
 * Implements Serializable for file-based persistence.
 */
public class Book implements Serializable {
    private static final long serialVersionUID = 1L;

    private String bookId;
    private String title;
    private String author;
    private String genre;
    private boolean isAvailable;
    private String issuedTo; // User ID of the person who borrowed the book

    public Book(String bookId, String title, String author, String genre) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isAvailable = true;
        this.issuedTo = null;
    }

    // Getters
    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public boolean isAvailable() { return isAvailable; }
    public String getIssuedTo() { return issuedTo; }

    // Setters
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setGenre(String genre) { this.genre = genre; }

    /**
     * Issues this book to a user.
     */
    public void issueBook(String userId) {
        this.isAvailable = false;
        this.issuedTo = userId;
    }

    /**
     * Returns this book to the library.
     */
    public void returnBook() {
        this.isAvailable = true;
        this.issuedTo = null;
    }

    @Override
    public String toString() {
        return String.format("%-8s %-25s %-20s %-15s %-12s %s",
                bookId, title, author, genre,
                isAvailable ? "Available" : "Issued",
                issuedTo != null ? issuedTo : "-");
    }
}
