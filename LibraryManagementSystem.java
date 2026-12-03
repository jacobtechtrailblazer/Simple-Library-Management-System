import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// CSC 1102: Structured and Object-Oriented Programming Practical
// Project: Library Management System
// Group Name: ___Group 13
/* Group Members: _Aratusinguza Jacob_26/U/03490/PS__2600703490
                  _Ezati Mary Immaculate_26/U/03504/PS_2600703504 
                  _Alinda Patience_26/U/03481/PSA_2600703481
                  _Wasike Emmanuel_26/U/0318_2600700318 
                  _Tebandeke Allan_26/U/03656/PS_2600703656 
_________________*/
// Group Leader: ________________________

// Class 1: Represents one book in the library.
class Book {
    private String bookId;
    private String title;
    private String author;
    private boolean borrowed;
// parameterised constructor
    public Book(String bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.borrowed = false;
    }
//getters
    public String getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return borrowed;
    }
//setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void borrowBook() {
        borrowed = true;
    }

    public void returnBook() {
        borrowed = false;
    }
}

// Class 2: Stores and manages books using an array.
class LibraryManager {
    private Book[] books;
    private int count;

    public LibraryManager() {
        books = new Book[100];
        count = 0;
    }

    public boolean addBook(Book book) {
        if (count >= books.length) {
            return false;
        }

        // Check that the book ID is not already in use.
        for (int i = 0; i < count; i++) {
            if (books[i].getBookId().equalsIgnoreCase(book.getBookId())) {
                return false;
            }
        }

        books[count] = book;
        count++;
        return true;
    }

    public Book searchBook(String bookId) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookId().equalsIgnoreCase(bookId)) {
                return books[i];
            }
        }
        return null;
    }

    public boolean borrowBook(String bookId) {
        Book book = searchBook(bookId);

        if (book == null || book.isBorrowed()) {
            return false;
        }

        book.borrowBook();
        return true;
    }

    public boolean returnBook(String bookId) {
        Book book = searchBook(bookId);

        if (book == null || !book.isBorrowed()) {
            return false;
        }

        book.returnBook();
        return true;
    }

    public boolean removeBook(String bookId) {
        for (int i = 0; i < count; i++) {
            if (books[i].getBookId().equalsIgnoreCase(bookId)) {
                if (books[i].isBorrowed()) {
                    return false;
                }

                // Shift remaining books to fill the empty position.
                for (int j = i; j < count - 1; j++) {
                    books[j] = books[j + 1];
                }

                books[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public int getCount() {
        return count;
    }

    public Book getBook(int index) {
        if (index >= 0 && index < count) {
            return books[index];
        }
        return null;
    }
}

// Class 3: Provides the graphical user interface.
public class LibraryManagementSystem extends JFrame implements ActionListener {
    private JTextField idField;
    private JTextField titleField;
    private JTextField authorField;
    private JTextArea outputArea;
    private LibraryManager library;

    public LibraryManagementSystem() {
        library = new LibraryManager();

        setTitle("Library Management System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Book details input panel.
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Book Details"));

        inputPanel.add(new JLabel("Book ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Book Title:"));
        titleField = new JTextField();
        inputPanel.add(titleField);

        inputPanel.add(new JLabel("Author:"));
        authorField = new JTextField();
        inputPanel.add(authorField);

        // Buttons for the main library operations.
        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 8, 8));
        addButton(buttonPanel, "Add Book", "ADD");
        addButton(buttonPanel, "View Books", "VIEW");
        addButton(buttonPanel, "Search Book", "SEARCH");
        addButton(buttonPanel, "Borrow Book", "BORROW");
        addButton(buttonPanel, "Return Book", "RETURN");
        addButton(buttonPanel, "Remove Book", "REMOVE");
        addButton(buttonPanel, "Clear Fields", "CLEAR");

        // Area where results are displayed.
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Library Records"));

        setLayout(new BorderLayout(10, 10));
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);
    }

    private void addButton(JPanel panel, String text, String command) {
        JButton button = new JButton(text);
        button.setActionCommand(command);
        button.addActionListener(this);
        panel.add(button);
    }

    public void actionPerformed(ActionEvent event) {
        String command = event.getActionCommand();

        // Switch statement handles the selected button.
        switch (command) {
            case "ADD":
                addBook();
                break;
            case "VIEW":
                viewBooks();
                break;
            case "SEARCH":
                searchBook();
                break;
            case "BORROW":
                borrowBook();
                break;
            case "RETURN":
                returnBook();
                break;
            case "REMOVE":
                removeBook();
                break;
            case "CLEAR":
                clearFields();
                break;
            default:
                JOptionPane.showMessageDialog(this, "Unknown action.");
        }
    }

    private void addBook() {
        String id = idField.getText().trim();
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();

        if (id.isEmpty() || title.isEmpty() || author.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all book details.");
        } else {
            Book book = new Book(id, title, author);

            if (library.addBook(book)) {
                JOptionPane.showMessageDialog(this, "Book added successfully.");
                clearFields();
                viewBooks();
            } else {
                JOptionPane.showMessageDialog(this,
                        "Book was not added. The ID may already exist or the library is full.");
            }
        }
    }

    private void viewBooks() {
        outputArea.setText("");

        if (library.getCount() == 0) {
            outputArea.setText("There are no books in the library yet.");
        } else {
            outputArea.append("ID\tTITLE\t\tAUTHOR\t\tSTATUS\n");
            outputArea.append("---------------------------------------------------------------\n");

            // For loop displays all books stored in the array.
            for (int i = 0; i < library.getCount(); i++) {
                Book book = library.getBook(i);
                String status;

                if (book.isBorrowed()) {
                    status = "Borrowed";
                } else {
                    status = "Available";
                }

                outputArea.append(book.getBookId() + "\t"
                        + book.getTitle() + "\t\t"
                        + book.getAuthor() + "\t\t"
                        + status + "\n");
            }

            outputArea.append("\nTotal books: " + library.getCount());
        }
    }

    private void searchBook() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter the book ID to search.");
        } else {
            Book book = library.searchBook(id);

            if (book == null) {
                outputArea.setText("Book not found.");
            } else {
                outputArea.setText("BOOK FOUND\n");
                outputArea.append("ID: " + book.getBookId() + "\n");
                outputArea.append("Title: " + book.getTitle() + "\n");
                outputArea.append("Author: " + book.getAuthor() + "\n");
                outputArea.append("Status: "
                        + (book.isBorrowed() ? "Borrowed" : "Available"));
            }
        }
    }

    private void borrowBook() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter the book ID to borrow.");
        } else if (library.borrowBook(id)) {
            JOptionPane.showMessageDialog(this, "Book borrowed successfully.");
            viewBooks();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Book not found or it has already been borrowed.");
        }
    }

    private void returnBook() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter the book ID to return.");
        } else if (library.returnBook(id)) {
            JOptionPane.showMessageDialog(this, "Book returned successfully.");
            viewBooks();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Book not found or it has not been borrowed.");
        }
    }

    private void removeBook() {
        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter the book ID to remove.");
        } else if (library.removeBook(id)) {
            JOptionPane.showMessageDialog(this, "Book removed successfully.");
            clearFields();
            viewBooks();
        } else {
            JOptionPane.showMessageDialog(this,
                    "Book not found, or it is currently borrowed.");
        }
    }

    private void clearFields() {
        idField.setText("");
        titleField.setText("");
        authorField.setText("");
        idField.requestFocus();
    }

    public static void main(String[] args) {
        // Start the Swing application.
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                LibraryManagementSystem app = new LibraryManagementSystem();
                app.setVisible(true);
            }
        });
    }
}
