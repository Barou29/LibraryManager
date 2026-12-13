package com.library.ui;

import com.library.model.*;
import com.library.service.Library;

import javax.swing.*;
import javax.swing.plaf.FontUIResource;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

public class MainFrame extends JFrame {
    private static final Color NAVY = Color.decode("#03045E");
    private static final Color BLUE = Color.decode("#0077B6");
    private static final Color CYAN = Color.decode("#00B4D8");
    private static final Color LIGHT = Color.decode("#90E0EF");
    private static final Color PALE = Color.decode("#CAF0F8");

    static {
        Font inter = new Font("Inter", Font.PLAIN, 13);
        try (InputStream in = MainFrame.class.getResourceAsStream("/fonts/Inter-Regular.ttf")) {
            if (in != null) inter = Font.createFont(Font.TRUETYPE_FONT, in).deriveFont(13f);
        } catch (Exception ignored) { }

        for (Object key : Collections.list(UIManager.getDefaults().keys())) {
            if (UIManager.get(key) instanceof FontUIResource) {
                UIManager.put(key, new FontUIResource(inter));
            }
        }
    }

    private Library library = new Library();
    private List<LibraryItem> currentList;

    private JTextField titleField = new JTextField();
    private JTextField authorField = new JTextField();
    private JTextField yearField = new JTextField();
    private JComboBox<String> genreBox = new JComboBox<>(new String[]{"Fiction", "Non-Fiction", "Science", "History", "Fantasy"});
    private JTextField searchField = new JTextField(15);

    private DefaultTableModel model;
    private JTable table;

    public MainFrame() {
        setTitle("Library Manager");
        setSize(900, 580);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        library.add(new Book(library.nextId(), "Pride and Prejudice", "Jane Austen", 1813, "Romance"));
        library.add(new Book(library.nextId(), "Cinderella", "Charles Perrault", 1697, "Fantasy"));
        library.add(new Magazine(library.nextId(), "Vogue", 2024, 3));

        JLabel title = new JLabel("Library Manager", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(BorderFactory.createEmptyBorder(14, 0, 14, 0));
        header.add(title, BorderLayout.CENTER);
        add(header, BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(0, 15));
        body.setBackground(PALE);
        body.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        add(body, BorderLayout.CENTER);

        styleField(titleField);
        styleField(authorField);
        styleField(yearField);
        styleField(searchField);
        searchField.setPreferredSize(new Dimension(220, 36));
        genreBox.setBackground(Color.WHITE);
        genreBox.setPreferredSize(new Dimension(0, 38));

        JPanel form = new JPanel(new GridLayout(2, 2, 25, 10));
        form.setOpaque(false);
        form.add(row("Title", titleField));
        form.add(row("Author", authorField));
        form.add(row("Year", yearField));
        form.add(row("Genre", genreBox));

        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        searchBar.setOpaque(false);
        JButton searchBtn = button("Search", BLUE, Color.WHITE);
        JButton clearBtn = button("Clear", LIGHT, NAVY);
        JLabel searchLbl = new JLabel("Search:");
        searchLbl.setForeground(NAVY);
        searchLbl.setFont(searchLbl.getFont().deriveFont(Font.BOLD));
        searchBar.add(searchLbl);
        searchBar.add(searchField);
        searchBar.add(searchBtn);
        searchBar.add(clearBtn);

        JPanel top = new JPanel(new BorderLayout(0, 12));
        top.setBackground(Color.WHITE);
        top.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(LIGHT),
                BorderFactory.createEmptyBorder(15, 20, 15, 20)));
        top.add(form, BorderLayout.CENTER);
        top.add(searchBar, BorderLayout.SOUTH);
        body.add(top, BorderLayout.NORTH);

        String[] cols = {"Title", "Author", "Year", "Genre", "Status"};
        model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(model);
        styleTable();
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(LIGHT));
        scroll.getViewport().setBackground(Color.WHITE);
        body.add(scroll, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        buttons.setOpaque(false);
        JButton addBtn = button("Add", BLUE, Color.WHITE);
        JButton editBtn = button("Edit", BLUE, Color.WHITE);
        JButton deleteBtn = button("Delete", BLUE, Color.WHITE);
        JButton borrowBtn = button("Borrow / Return", BLUE, Color.WHITE);
        buttons.add(addBtn);
        buttons.add(editBtn);
        buttons.add(deleteBtn);
        buttons.add(borrowBtn);
        body.add(buttons, BorderLayout.SOUTH);

        refreshTable(library.getAll());

        addBtn.addActionListener(e -> addBook());
        editBtn.addActionListener(e -> editBook());
        deleteBtn.addActionListener(e -> deleteItem());
        borrowBtn.addActionListener(e -> toggleBorrow());
        searchBtn.addActionListener(e -> refreshTable(library.search(searchField.getText())));
        clearBtn.addActionListener(e -> { searchField.setText(""); refreshTable(library.getAll()); });

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row == -1) return;
            if (currentList.get(row) instanceof Book b) {
                titleField.setText(b.getTitle());
                authorField.setText(b.getAuthor());
                yearField.setText(String.valueOf(b.getYear()));
                genreBox.setSelectedItem(b.getGenre());
            } else {
                clearForm();
            }
        });

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (e.getClickCount() == 2 && row != -1) {
                    LibraryItem item = currentList.get(row);
                    JOptionPane.showMessageDialog(MainFrame.this, item.getDetails());
                }
            }
        });
    }

    private JPanel row(String text, JComponent field) {
        JLabel label = new JLabel(text);
        label.setPreferredSize(new Dimension(70, 30));
        label.setForeground(NAVY);
        label.setFont(label.getFont().deriveFont(Font.BOLD));
        JPanel p = new JPanel(new BorderLayout(8, 0));
        p.setOpaque(false);
        p.add(label, BorderLayout.WEST);
        p.add(field, BorderLayout.CENTER);
        return p;
    }

    private void styleField(JTextField f) {
        f.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(CYAN),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)));
    }

    private JButton button(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFont(b.getFont().deriveFont(Font.BOLD));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setPreferredSize(new Dimension(140, 36));
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return b;
    }

    private void styleTable() {
        table.setRowHeight(30);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 34));
        table.getTableHeader().setReorderingAllowed(false);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            {
                setHorizontalAlignment(CENTER);
            }

            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean focus, int r, int c) {
                super.getTableCellRendererComponent(t, v, sel, false, r, c);
                setBackground(sel ? LIGHT : (r % 2 == 0 ? Color.WHITE : PALE));
                setForeground(NAVY);
                return this;
            }
        });
    }

    private void reload() {
        refreshTable(library.search(searchField.getText()));
    }

    private void refreshTable(List<LibraryItem> list) {
        currentList = list;
        model.setRowCount(0);
        for (LibraryItem item : list) {
            String author = (item instanceof Book b) ? b.getAuthor() : "Issue #" + ((Magazine) item).getIssueNumber();
            String genre = (item instanceof Book b) ? b.getGenre() : "Magazine";
            String status = "Available";
            if (item instanceof Borrowable br && br.isBorrowed()) {
                String name = (item instanceof Book b) ? b.getBorrowerName() : ((Magazine) item).getBorrowerName();
                status = "Borrowed (" + name + ")";
            }
            model.addRow(new Object[]{item.getTitle(), author, item.getYear(), genre, status});
        }
    }

    private void addBook() {
        try {
            int year = Integer.parseInt(yearField.getText().trim());
            Book b = new Book(library.nextId(), titleField.getText(), authorField.getText(), year, (String) genreBox.getSelectedItem());
            library.add(b);
            searchField.setText("");
            reload();
            clearForm();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year must be a whole number.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void editBook() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first.");
            return;
        }
        if (!(currentList.get(row) instanceof Book b)) {
            JOptionPane.showMessageDialog(this, "Only books can be edited.");
            return;
        }
        try {
            int year = Integer.parseInt(yearField.getText().trim());
            library.updateBook(b, titleField.getText(), authorField.getText(), year, (String) genreBox.getSelectedItem());
            reload();
            clearForm();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year must be a whole number.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteItem() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Delete selected item?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            library.remove(currentList.get(row));
            reload();
            clearForm();
        }
    }

    private void toggleBorrow() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a row first.");
            return;
        }
        if (currentList.get(row) instanceof Borrowable br) {
            if (br.isBorrowed()) {
                br.returnItem();
            } else {
                String name = JOptionPane.showInputDialog(this, "Borrower's name:");
                if (name != null) {
                    try {
                        br.borrow(name);
                    } catch (IllegalArgumentException ex) {
                        JOptionPane.showMessageDialog(this, ex.getMessage());
                    }
                }
            }
            reload();
        }
    }

    private void clearForm() {
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        genreBox.setSelectedIndex(0);
    }
}