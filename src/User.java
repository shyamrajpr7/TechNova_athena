import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a User (library member) in the Library Management System.
 * Implements Serializable for file-based persistence.
 */
public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private String userId;
    private String name;
    private String email;
    private String phone;
    private List<String> borrowedBookIds; // List of book IDs currently borrowed

    public User(String userId, String name, String email, String phone) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.borrowedBookIds = new ArrayList<>();
    }

    // Getters
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public List<String> getBorrowedBookIds() { return borrowedBookIds; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }

    /**
     * Adds a book ID to the user's borrowed list.
     */
    public void borrowBook(String bookId) {
        borrowedBookIds.add(bookId);
    }

    /**
     * Removes a book ID from the user's borrowed list.
     */
    public void returnBook(String bookId) {
        borrowedBookIds.remove(bookId);
    }

    /**
     * Returns the number of books currently borrowed.
     */
    public int getBorrowedCount() {
        return borrowedBookIds.size();
    }

    @Override
    public String toString() {
        return String.format("%-8s %-20s %-25s %-15s Borrowed: %d",
                userId, name, email, phone, borrowedBookIds.size());
    }
}
