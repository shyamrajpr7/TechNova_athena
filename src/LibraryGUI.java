import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.*;
import java.util.List;

/**
 * Modern Swing GUI for the Library Management System.
 * Features a sidebar navigation, styled panels, and smooth interactions.
 */
public class LibraryGUI extends JFrame {
    private Library library;
    private CardLayout cardLayout;
    private JPanel contentPanel;

    // Color Palette — Deep indigo / violet theme
    private static final Color BG_DARK       = new Color(15, 15, 35);
    private static final Color BG_SIDEBAR    = new Color(20, 20, 50);
    private static final Color BG_CARD       = new Color(30, 30, 65);
    private static final Color BG_CARD_HOVER = new Color(40, 40, 80);
    private static final Color BG_INPUT      = new Color(25, 25, 55);
    private static final Color ACCENT        = new Color(120, 90, 255);
    private static final Color ACCENT_LIGHT  = new Color(150, 120, 255);
    private static final Color ACCENT_GREEN  = new Color(80, 220, 150);
    private static final Color ACCENT_ORANGE = new Color(255, 170, 60);
    private static final Color ACCENT_RED    = new Color(255, 90, 90);
    private static final Color TEXT_PRIMARY   = new Color(230, 230, 250);
    private static final Color TEXT_SECONDARY = new Color(160, 160, 200);
    private static final Color BORDER_COLOR  = new Color(60, 60, 100);

    // Fonts
    private static final Font FONT_TITLE   = new Font("Segoe UI", Font.BOLD, 26);
    private static final Font FONT_HEADING = new Font("Segoe UI", Font.BOLD, 18);
    private static final Font FONT_BODY    = new Font("Segoe UI", Font.PLAIN, 14);
    private static final Font FONT_SMALL   = new Font("Segoe UI", Font.PLAIN, 12);
    private static final Font FONT_BUTTON  = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_NAV     = new Font("Segoe UI", Font.BOLD, 14);
    private static final Font FONT_STAT    = new Font("Segoe UI", Font.BOLD, 32);

    // Sidebar button tracking
    private JButton activeNavButton = null;

    public LibraryGUI() {
        library = new Library();
        initUI();
    }

    private void initUI() {
        setTitle("Athena — Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 720);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_DARK);
        setLayout(new BorderLayout());

        // ── Sidebar ──
        JPanel sidebar = createSidebar();
        add(sidebar, BorderLayout.WEST);

        // ── Content Area ──
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(BG_DARK);

        contentPanel.add(createDashboardPanel(), "dashboard");
        contentPanel.add(createBooksPanel(), "books");
        contentPanel.add(createUsersPanel(), "users");
        contentPanel.add(createIssuePanel(), "issue");
        contentPanel.add(createReturnPanel(), "return");

        add(contentPanel, BorderLayout.CENTER);
        cardLayout.show(contentPanel, "dashboard");
    }

    // ═══════════════════════════════════════════════════════
    //  SIDEBAR
    // ═══════════════════════════════════════════════════════
    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(BG_SIDEBAR);
        sidebar.setPreferredSize(new Dimension(220, 0));
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, BORDER_COLOR));

        // Logo / Title
        JPanel logoPanel = new JPanel();
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
        logoPanel.setBackground(BG_SIDEBAR);
        logoPanel.setBorder(BorderFactory.createEmptyBorder(25, 20, 25, 20));

        JLabel logoIcon = new JLabel("\uD83D\uDCDA"); // 📚
        logoIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 36));
        logoIcon.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel logoText = new JLabel("Athena");
        logoText.setFont(FONT_TITLE);
        logoText.setForeground(TEXT_PRIMARY);
        logoText.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel tagline = new JLabel("Library System");
        tagline.setFont(FONT_SMALL);
        tagline.setForeground(TEXT_SECONDARY);
        tagline.setAlignmentX(Component.LEFT_ALIGNMENT);

        logoPanel.add(logoIcon);
        logoPanel.add(Box.createVerticalStrut(5));
        logoPanel.add(logoText);
        logoPanel.add(tagline);
        sidebar.add(logoPanel);

        // Separator
        JSeparator sep = new JSeparator();
        sep.setForeground(BORDER_COLOR);
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sidebar.add(sep);

        sidebar.add(Box.createVerticalStrut(15));

        // Navigation Label
        JLabel navLabel = new JLabel("  NAVIGATION");
        navLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
        navLabel.setForeground(TEXT_SECONDARY);
        navLabel.setBorder(BorderFactory.createEmptyBorder(0, 15, 8, 0));
        navLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        navLabel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        sidebar.add(navLabel);

        // Nav Buttons
        JButton dashBtn  = createNavButton("\u25A0  Dashboard", "dashboard");
        JButton booksBtn = createNavButton("\u25A0  Books", "books");
        JButton usersBtn = createNavButton("\u25A0  Users", "users");
        JButton issueBtn = createNavButton("\u25A0  Issue Book", "issue");
        JButton retBtn   = createNavButton("\u25A0  Return Book", "return");

        sidebar.add(dashBtn);
        sidebar.add(Box.createVerticalStrut(4));
        sidebar.add(booksBtn);
        sidebar.add(Box.createVerticalStrut(4));
        sidebar.add(usersBtn);
        sidebar.add(Box.createVerticalStrut(4));
        sidebar.add(issueBtn);
        sidebar.add(Box.createVerticalStrut(4));
        sidebar.add(retBtn);

        // Set dashboard as active by default
        activeNavButton = dashBtn;
        dashBtn.setBackground(ACCENT);
        dashBtn.setForeground(Color.WHITE);

        sidebar.add(Box.createVerticalGlue());

        // Footer
        JLabel footer = new JLabel("  v1.0 — Java Swing");
        footer.setFont(FONT_SMALL);
        footer.setForeground(new Color(100, 100, 140));
        footer.setBorder(BorderFactory.createEmptyBorder(0, 15, 20, 0));
        sidebar.add(footer);

        return sidebar;
    }

    private JButton createNavButton(String text, String cardName) {
        JButton btn = new JButton(text);
        btn.setFont(FONT_NAV);
        btn.setForeground(TEXT_SECONDARY);
        btn.setBackground(BG_SIDEBAR);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 10));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (btn != activeNavButton) {
                    btn.setBackground(BG_CARD);
                    btn.setForeground(TEXT_PRIMARY);
                }
            }
            @Override
            public void mouseExited(MouseEvent e) {
                if (btn != activeNavButton) {
                    btn.setBackground(BG_SIDEBAR);
                    btn.setForeground(TEXT_SECONDARY);
                }
            }
        });

        btn.addActionListener(e -> {
            if (activeNavButton != null) {
                activeNavButton.setBackground(BG_SIDEBAR);
                activeNavButton.setForeground(TEXT_SECONDARY);
            }
            btn.setBackground(ACCENT);
            btn.setForeground(Color.WHITE);
            activeNavButton = btn;
            cardLayout.show(contentPanel, cardName);

            // Refresh panels when navigated
            refreshPanel(cardName);
        });

        return btn;
    }

    // ═══════════════════════════════════════════════════════
    //  DASHBOARD PANEL
    // ═══════════════════════════════════════════════════════
    private JPanel dashboardPanel;
    private JLabel statTotalBooks, statAvailable, statIssued, statUsers;

    private JPanel createDashboardPanel() {
        dashboardPanel = new JPanel(new BorderLayout());
        dashboardPanel.setBackground(BG_DARK);
        dashboardPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_DARK);
        JLabel title = new JLabel("Dashboard");
        title.setFont(FONT_TITLE);
        title.setForeground(TEXT_PRIMARY);
        JLabel subtitle = new JLabel("Overview of your library");
        subtitle.setFont(FONT_BODY);
        subtitle.setForeground(TEXT_SECONDARY);

        JPanel titleGroup = new JPanel();
        titleGroup.setLayout(new BoxLayout(titleGroup, BoxLayout.Y_AXIS));
        titleGroup.setBackground(BG_DARK);
        titleGroup.add(title);
        titleGroup.add(Box.createVerticalStrut(4));
        titleGroup.add(subtitle);
        header.add(titleGroup, BorderLayout.WEST);
        dashboardPanel.add(header, BorderLayout.NORTH);

        // Stats Cards
        JPanel statsGrid = new JPanel(new GridLayout(1, 4, 20, 0));
        statsGrid.setBackground(BG_DARK);
        statsGrid.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));

        statTotalBooks = new JLabel("0");
        statAvailable  = new JLabel("0");
        statIssued     = new JLabel("0");
        statUsers      = new JLabel("0");

        statsGrid.add(createStatCard("Total Books", statTotalBooks, ACCENT));
        statsGrid.add(createStatCard("Available", statAvailable, ACCENT_GREEN));
        statsGrid.add(createStatCard("Issued", statIssued, ACCENT_ORANGE));
        statsGrid.add(createStatCard("Members", statUsers, ACCENT_LIGHT));

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(BG_DARK);
        center.add(statsGrid, BorderLayout.NORTH);

        // Quick Actions
        JPanel quickActions = new JPanel(new GridLayout(1, 3, 20, 0));
        quickActions.setBackground(BG_DARK);
        quickActions.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));

        quickActions.add(createQuickActionCard("Add a Book", "Register a new book into the library catalog", ACCENT, "books"));
        quickActions.add(createQuickActionCard("Issue a Book", "Lend a book to a registered member", ACCENT_GREEN, "issue"));
        quickActions.add(createQuickActionCard("Return a Book", "Process a book return from a member", ACCENT_ORANGE, "return"));

        center.add(quickActions, BorderLayout.CENTER);
        dashboardPanel.add(center, BorderLayout.CENTER);

        refreshDashboard();
        return dashboardPanel;
    }

    private JPanel createStatCard(String label, JLabel valueLabel, Color accentColor) {
        JPanel card = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_CARD);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 16, 16));
                // Accent bar at top
                g2.setColor(accentColor);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), 4, 4, 4));
                g2.dispose();
            }
        };
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lbl = new JLabel(label);
        lbl.setFont(FONT_SMALL);
        lbl.setForeground(TEXT_SECONDARY);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        valueLabel.setFont(FONT_STAT);
        valueLabel.setForeground(accentColor);
        valueLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(lbl);
        card.add(Box.createVerticalStrut(8));
        card.add(valueLabel);

        return card;
    }

    private JPanel createQuickActionCard(String title, String desc, Color accentColor, String targetCard) {
        JPanel card = new JPanel() {
            private boolean hovered = false;

            {
                addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        hovered = true;
                        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                        repaint();
                    }
                    @Override
                    public void mouseExited(MouseEvent e) {
                        hovered = false;
                        setCursor(Cursor.getDefaultCursor());
                        repaint();
                    }
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        cardLayout.show(contentPanel, targetCard);
                        refreshPanel(targetCard);
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(hovered ? BG_CARD_HOVER : BG_CARD);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 16, 16));
                // Bottom accent line
                g2.setColor(accentColor);
                g2.fill(new RoundRectangle2D.Double(20, getHeight() - 4, getWidth() - 40, 3, 3, 3));
                g2.dispose();
            }
        };
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setOpaque(false);
        card.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLbl = new JLabel(title);
        titleLbl.setFont(FONT_HEADING);
        titleLbl.setForeground(TEXT_PRIMARY);
        titleLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descLbl = new JLabel("<html><body style='width: 150px'>" + desc + "</body></html>");
        descLbl.setFont(FONT_SMALL);
        descLbl.setForeground(TEXT_SECONDARY);
        descLbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel arrow = new JLabel("→");
        arrow.setFont(FONT_HEADING);
        arrow.setForeground(accentColor);
        arrow.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(titleLbl);
        card.add(Box.createVerticalStrut(8));
        card.add(descLbl);
        card.add(Box.createVerticalGlue());
        card.add(arrow);

        return card;
    }

    private void refreshDashboard() {
        statTotalBooks.setText(String.valueOf(library.getTotalBooks()));
        statAvailable.setText(String.valueOf(library.getAvailableCount()));
        statIssued.setText(String.valueOf(library.getIssuedCount()));
        statUsers.setText(String.valueOf(library.getTotalUsers()));
    }

    // ═══════════════════════════════════════════════════════
    //  BOOKS PANEL
    // ═══════════════════════════════════════════════════════
    private DefaultTableModel booksTableModel;

    private JPanel createBooksPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_DARK);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // Header
        JPanel header = createSectionHeader("Books Management", "Add, remove, and search books in the catalog");

        // Action bar
        JPanel actionBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actionBar.setBackground(BG_DARK);
        actionBar.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));

        JButton addBtn = createStyledButton("+ Add Book", ACCENT);
        JButton removeBtn = createStyledButton("Remove Selected", ACCENT_RED);
        JTextField searchField = createStyledTextField("Search by title, author, or genre...", 25);
        JButton searchBtn = createStyledButton("Search", ACCENT_LIGHT);
        JButton showAllBtn = createStyledButton("Show All", ACCENT_GREEN);

        actionBar.add(addBtn);
        actionBar.add(removeBtn);
        actionBar.add(Box.createHorizontalStrut(20));
        actionBar.add(searchField);
        actionBar.add(searchBtn);
        actionBar.add(showAllBtn);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG_DARK);
        top.add(header, BorderLayout.NORTH);
        top.add(actionBar, BorderLayout.SOUTH);
        panel.add(top, BorderLayout.NORTH);

        // Table
        String[] columns = {"Book ID", "Title", "Author", "Genre", "Status", "Issued To"};
        booksTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = createStyledTable(booksTableModel);
        JScrollPane scrollPane = createStyledScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        // ── Actions ──
        addBtn.addActionListener(e -> showAddBookDialog());
        removeBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                showMessage("Please select a book to remove.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String bookId = (String) booksTableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Remove book \"" + booksTableModel.getValueAt(row, 1) + "\"?",
                    "Confirm Removal", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (library.removeBook(bookId)) {
                    refreshBooksTable(library.getAllBooks());
                    refreshDashboard();
                    showMessage("Book removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    showMessage("Cannot remove. The book may be currently issued.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        searchBtn.addActionListener(e -> {
            String query = searchField.getText().trim();
            if (query.isEmpty() || query.equals("Search by title, author, or genre...")) {
                refreshBooksTable(library.getAllBooks());
            } else {
                refreshBooksTable(library.searchBooks(query));
            }
        });
        searchField.addActionListener(e -> searchBtn.doClick());
        showAllBtn.addActionListener(e -> {
            searchField.setText("");
            refreshBooksTable(library.getAllBooks());
        });

        refreshBooksTable(library.getAllBooks());
        return panel;
    }

    private void showAddBookDialog() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(BG_CARD);
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField idField    = new JTextField(15);
        JTextField titleField = new JTextField(15);
        JTextField authorField= new JTextField(15);
        JTextField genreField = new JTextField(15);

        styleDialogField(idField);
        styleDialogField(titleField);
        styleDialogField(authorField);
        styleDialogField(genreField);

        addFormRow(form, gbc, 0, "Book ID:", idField);
        addFormRow(form, gbc, 1, "Title:", titleField);
        addFormRow(form, gbc, 2, "Author:", authorField);
        addFormRow(form, gbc, 3, "Genre:", genreField);

        int result = JOptionPane.showConfirmDialog(this, form, "Add New Book",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String id = idField.getText().trim();
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            String genre = genreField.getText().trim();

            if (id.isEmpty() || title.isEmpty() || author.isEmpty()) {
                showMessage("Book ID, Title, and Author are required.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (library.addBook(id, title, author, genre.isEmpty() ? "General" : genre)) {
                refreshBooksTable(library.getAllBooks());
                refreshDashboard();
                showMessage("Book \"" + title + "\" added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                showMessage("A book with ID \"" + id + "\" already exists.", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void refreshBooksTable(List<Book> books) {
        booksTableModel.setRowCount(0);
        for (Book b : books) {
            booksTableModel.addRow(new Object[]{
                    b.getBookId(), b.getTitle(), b.getAuthor(), b.getGenre(),
                    b.isAvailable() ? "Available" : "Issued",
                    b.getIssuedTo() != null ? b.getIssuedTo() : "—"
            });
        }
    }

    // ═══════════════════════════════════════════════════════
    //  USERS PANEL
    // ═══════════════════════════════════════════════════════
    private DefaultTableModel usersTableModel;

    private JPanel createUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_DARK);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JPanel header = createSectionHeader("User Management", "Register and manage library members");

        JPanel actionBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        actionBar.setBackground(BG_DARK);
        actionBar.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));

        JButton addBtn = createStyledButton("+ Register User", ACCENT);
        JButton removeBtn = createStyledButton("Remove Selected", ACCENT_RED);
        actionBar.add(addBtn);
        actionBar.add(removeBtn);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG_DARK);
        top.add(header, BorderLayout.NORTH);
        top.add(actionBar, BorderLayout.SOUTH);
        panel.add(top, BorderLayout.NORTH);

        String[] columns = {"User ID", "Name", "Email", "Phone", "Books Borrowed"};
        usersTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = createStyledTable(usersTableModel);
        JScrollPane scrollPane = createStyledScrollPane(table);
        panel.add(scrollPane, BorderLayout.CENTER);

        addBtn.addActionListener(e -> showAddUserDialog());
        removeBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                showMessage("Please select a user to remove.", "No Selection", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String userId = (String) usersTableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Remove user \"" + usersTableModel.getValueAt(row, 1) + "\"?",
                    "Confirm Removal", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (library.removeUser(userId)) {
                    refreshUsersTable();
                    refreshDashboard();
                    showMessage("User removed successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    showMessage("Cannot remove. User may still have borrowed books.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        refreshUsersTable();
        return panel;
    }

    private void showAddUserDialog() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(BG_CARD);
        form.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JTextField idField    = new JTextField(15);
        JTextField nameField  = new JTextField(15);
        JTextField emailField = new JTextField(15);
        JTextField phoneField = new JTextField(15);

        styleDialogField(idField);
        styleDialogField(nameField);
        styleDialogField(emailField);
        styleDialogField(phoneField);

        addFormRow(form, gbc, 0, "User ID:", idField);
        addFormRow(form, gbc, 1, "Name:", nameField);
        addFormRow(form, gbc, 2, "Email:", emailField);
        addFormRow(form, gbc, 3, "Phone:", phoneField);

        int result = JOptionPane.showConfirmDialog(this, form, "Register New User",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();

            if (id.isEmpty() || name.isEmpty()) {
                showMessage("User ID and Name are required.", "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (library.addUser(id, name, email, phone)) {
                refreshUsersTable();
                refreshDashboard();
                showMessage("User \"" + name + "\" registered successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                showMessage("A user with ID \"" + id + "\" already exists.", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void refreshUsersTable() {
        usersTableModel.setRowCount(0);
        for (User u : library.getAllUsers()) {
            usersTableModel.addRow(new Object[]{
                    u.getUserId(), u.getName(), u.getEmail(), u.getPhone(),
                    u.getBorrowedCount()
            });
        }
    }

    // ═══════════════════════════════════════════════════════
    //  ISSUE BOOK PANEL
    // ═══════════════════════════════════════════════════════
    private DefaultTableModel availableBooksTableModel;

    private JPanel createIssuePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_DARK);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JPanel header = createSectionHeader("Issue a Book", "Lend an available book to a registered member");

        // Form
        JPanel formCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_CARD);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 16, 16));
                g2.dispose();
            }
        };
        formCard.setOpaque(false);
        formCard.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 15));
        formCard.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JTextField bookIdField = createStyledTextField("Book ID", 12);
        JTextField userIdField = createStyledTextField("User ID", 12);
        JButton issueBtn = createStyledButton("Issue Book", ACCENT_GREEN);

        formCard.add(createFieldLabel("Book ID:"));
        formCard.add(bookIdField);
        formCard.add(Box.createHorizontalStrut(10));
        formCard.add(createFieldLabel("User ID:"));
        formCard.add(userIdField);
        formCard.add(Box.createHorizontalStrut(10));
        formCard.add(issueBtn);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG_DARK);
        top.add(header, BorderLayout.NORTH);
        top.add(formCard, BorderLayout.SOUTH);
        top.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        panel.add(top, BorderLayout.NORTH);

        // Available books table
        JLabel tableLabel = new JLabel("Available Books");
        tableLabel.setFont(FONT_HEADING);
        tableLabel.setForeground(TEXT_PRIMARY);

        String[] columns = {"Book ID", "Title", "Author", "Genre"};
        availableBooksTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = createStyledTable(availableBooksTableModel);
        JScrollPane scrollPane = createStyledScrollPane(table);

        // Click table row to populate book ID
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    bookIdField.setText((String) availableBooksTableModel.getValueAt(row, 0));
                    bookIdField.setForeground(TEXT_PRIMARY);
                }
            }
        });

        JPanel tablePanel = new JPanel(new BorderLayout(0, 10));
        tablePanel.setBackground(BG_DARK);
        tablePanel.add(tableLabel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        panel.add(tablePanel, BorderLayout.CENTER);

        issueBtn.addActionListener(e -> {
            String bookId = bookIdField.getText().trim();
            String userId = userIdField.getText().trim();
            if (bookId.isEmpty() || bookId.equals("Book ID") || userId.isEmpty() || userId.equals("User ID")) {
                showMessage("Please enter both Book ID and User ID.", "Input Required", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String result = library.issueBook(bookId, userId);
            if (result.startsWith("SUCCESS")) {
                showMessage(result.substring(9), "Book Issued", JOptionPane.INFORMATION_MESSAGE);
                bookIdField.setText("");
                userIdField.setText("");
                refreshAvailableBooksTable();
                refreshDashboard();
            } else {
                showMessage(result, "Issue Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        refreshAvailableBooksTable();
        return panel;
    }

    private void refreshAvailableBooksTable() {
        availableBooksTableModel.setRowCount(0);
        for (Book b : library.getAvailableBooks()) {
            availableBooksTableModel.addRow(new Object[]{
                    b.getBookId(), b.getTitle(), b.getAuthor(), b.getGenre()
            });
        }
    }

    // ═══════════════════════════════════════════════════════
    //  RETURN BOOK PANEL
    // ═══════════════════════════════════════════════════════
    private DefaultTableModel issuedBooksTableModel;

    private JPanel createReturnPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_DARK);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JPanel header = createSectionHeader("Return a Book", "Process a book return from a member");

        // Form
        JPanel formCard = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_CARD);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 16, 16));
                g2.dispose();
            }
        };
        formCard.setOpaque(false);
        formCard.setLayout(new FlowLayout(FlowLayout.LEFT, 15, 15));
        formCard.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JTextField bookIdField = createStyledTextField("Book ID", 15);
        JButton returnBtn = createStyledButton("Return Book", ACCENT_ORANGE);

        formCard.add(createFieldLabel("Book ID:"));
        formCard.add(bookIdField);
        formCard.add(Box.createHorizontalStrut(10));
        formCard.add(returnBtn);

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(BG_DARK);
        top.add(header, BorderLayout.NORTH);
        top.add(formCard, BorderLayout.SOUTH);
        top.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        panel.add(top, BorderLayout.NORTH);

        // Issued books table
        JLabel tableLabel = new JLabel("Currently Issued Books");
        tableLabel.setFont(FONT_HEADING);
        tableLabel.setForeground(TEXT_PRIMARY);

        String[] columns = {"Book ID", "Title", "Author", "Issued To"};
        issuedBooksTableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = createStyledTable(issuedBooksTableModel);
        JScrollPane scrollPane = createStyledScrollPane(table);

        // Click table row to populate book ID
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    bookIdField.setText((String) issuedBooksTableModel.getValueAt(row, 0));
                    bookIdField.setForeground(TEXT_PRIMARY);
                }
            }
        });

        JPanel tablePanel = new JPanel(new BorderLayout(0, 10));
        tablePanel.setBackground(BG_DARK);
        tablePanel.add(tableLabel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        panel.add(tablePanel, BorderLayout.CENTER);

        returnBtn.addActionListener(e -> {
            String bookId = bookIdField.getText().trim();
            if (bookId.isEmpty() || bookId.equals("Book ID")) {
                showMessage("Please enter a Book ID.", "Input Required", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String result = library.returnBook(bookId);
            if (result.startsWith("SUCCESS")) {
                showMessage(result.substring(9), "Book Returned", JOptionPane.INFORMATION_MESSAGE);
                bookIdField.setText("");
                refreshIssuedBooksTable();
                refreshDashboard();
            } else {
                showMessage(result, "Return Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        refreshIssuedBooksTable();
        return panel;
    }

    private void refreshIssuedBooksTable() {
        issuedBooksTableModel.setRowCount(0);
        for (Book b : library.getIssuedBooks()) {
            issuedBooksTableModel.addRow(new Object[]{
                    b.getBookId(), b.getTitle(), b.getAuthor(), b.getIssuedTo()
            });
        }
    }

    // ═══════════════════════════════════════════════════════
    //  UI HELPER METHODS
    // ═══════════════════════════════════════════════════════

    private void refreshPanel(String name) {
        switch (name) {
            case "dashboard": refreshDashboard(); break;
            case "books": refreshBooksTable(library.getAllBooks()); break;
            case "users": refreshUsersTable(); break;
            case "issue": refreshAvailableBooksTable(); break;
            case "return": refreshIssuedBooksTable(); break;
        }
    }

    private JPanel createSectionHeader(String title, String subtitle) {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setBackground(BG_DARK);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(FONT_TITLE);
        titleLabel.setForeground(TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(FONT_BODY);
        subtitleLabel.setForeground(TEXT_SECONDARY);
        subtitleLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        header.add(titleLabel);
        header.add(Box.createVerticalStrut(4));
        header.add(subtitleLabel);

        return header;
    }

    private JButton createStyledButton(String text, Color color) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isPressed()) {
                    g2.setColor(color.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(color.brighter());
                } else {
                    g2.setColor(color);
                }
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 10, 10));
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_BUTTON);
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        return btn;
    }

    private JTextField createStyledTextField(String placeholder, int columns) {
        JTextField field = new JTextField(columns);
        field.setFont(FONT_BODY);
        field.setForeground(TEXT_SECONDARY);
        field.setBackground(BG_INPUT);
        field.setCaretColor(TEXT_PRIMARY);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR, 1),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        field.setText(placeholder);

        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(TEXT_PRIMARY);
                }
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(ACCENT, 1),
                        BorderFactory.createEmptyBorder(6, 10, 6, 10)
                ));
            }
            @Override
            public void focusLost(FocusEvent e) {
                if (field.getText().trim().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(TEXT_SECONDARY);
                }
                field.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER_COLOR, 1),
                        BorderFactory.createEmptyBorder(6, 10, 6, 10)
                ));
            }
        });
        return field;
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_BODY);
        label.setForeground(TEXT_PRIMARY);
        return label;
    }

    private void styleDialogField(JTextField field) {
        field.setFont(FONT_BODY);
        field.setBackground(BG_INPUT);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(TEXT_PRIMARY);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
    }

    private void addFormRow(JPanel form, GridBagConstraints gbc, int row, String label, JComponent field) {
        gbc.gridx = 0; gbc.gridy = row; gbc.weightx = 0;
        JLabel lbl = new JLabel(label);
        lbl.setFont(FONT_BODY);
        lbl.setForeground(TEXT_PRIMARY);
        form.add(lbl, gbc);

        gbc.gridx = 1; gbc.weightx = 1.0;
        form.add(field, gbc);
    }

    private JTable createStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setFont(FONT_BODY);
        table.setForeground(TEXT_PRIMARY);
        table.setBackground(BG_CARD);
        table.setGridColor(BORDER_COLOR);
        table.setSelectionBackground(ACCENT);
        table.setSelectionForeground(Color.WHITE);
        table.setRowHeight(36);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setFillsViewportHeight(true);

        // Header styling
        JTableHeader header = table.getTableHeader();
        header.setFont(FONT_BUTTON);
        header.setBackground(BG_SIDEBAR);
        header.setForeground(TEXT_SECONDARY);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, ACCENT));
        header.setReorderingAllowed(false);

        // Custom renderer for status column highlighting
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value,
                        isSelected, hasFocus, row, column);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? BG_CARD : new Color(35, 35, 70));
                    c.setForeground(TEXT_PRIMARY);

                    if (value != null) {
                        String val = value.toString();
                        if (val.equals("Available")) {
                            c.setForeground(ACCENT_GREEN);
                        } else if (val.equals("Issued")) {
                            c.setForeground(ACCENT_ORANGE);
                        }
                    }
                }
                setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
                return c;
            }
        });

        return table;
    }

    private JScrollPane createStyledScrollPane(JTable table) {
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(BORDER_COLOR));
        scrollPane.getViewport().setBackground(BG_CARD);
        return scrollPane;
    }

    private void showMessage(String message, String title, int messageType) {
        JOptionPane.showMessageDialog(this, message, title, messageType);
    }
}
