import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Handles file-based persistence for books and users.
 * Uses Java Serialization to store/load data from .dat files.
 */
public class FileManager {
    private static final String DATA_DIR = "data";
    private static final String BOOKS_FILE = DATA_DIR + File.separator + "books.dat";
    private static final String USERS_FILE = DATA_DIR + File.separator + "users.dat";

    /**
     * Ensures the data directory exists.
     */
    public static void initDataDirectory() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    /**
     * Saves the list of books to a file.
     */
    @SuppressWarnings("unchecked")
    public static void saveBooks(List<Book> books) {
        initDataDirectory();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(BOOKS_FILE))) {
            oos.writeObject(new ArrayList<>(books));
            System.out.println("[FileManager] Books saved successfully.");
        } catch (IOException e) {
            System.err.println("[FileManager] Error saving books: " + e.getMessage());
        }
    }

    /**
     * Loads the list of books from a file.
     */
    @SuppressWarnings("unchecked")
    public static List<Book> loadBooks() {
        initDataDirectory();
        File file = new File(BOOKS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Book>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("[FileManager] Error loading books: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    /**
     * Saves the list of users to a file.
     */
    @SuppressWarnings("unchecked")
    public static void saveUsers(List<User> users) {
        initDataDirectory();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USERS_FILE))) {
            oos.writeObject(new ArrayList<>(users));
            System.out.println("[FileManager] Users saved successfully.");
        } catch (IOException e) {
            System.err.println("[FileManager] Error saving users: " + e.getMessage());
        }
    }

    /**
     * Loads the list of users from a file.
     */
    @SuppressWarnings("unchecked")
    public static List<User> loadUsers() {
        initDataDirectory();
        File file = new File(USERS_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<User>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("[FileManager] Error loading users: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
