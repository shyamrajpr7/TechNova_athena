import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Entry point for the Library Management System.
 */
public class Main {
    public static void main(String[] args) {
        // Set system look and feel or default cross-platform look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Ignore and use default
        }

        // Run the GUI on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            LibraryGUI frame = new LibraryGUI();
            frame.setVisible(true);
        });
    }
}
