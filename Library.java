import java.util.ArrayList;
import java.io.*;
import java.nio.file.*;

public class Library {

    private ArrayList<Book> books;
    private int nextBookId;

    private final String DATA_FILE = "data/books.txt";

    public Library() {
        books = new ArrayList<>();
        nextBookId = 1;

        loadBooks();
    }

    // Add a new book
    public void addBook(String title, String author) {

        Book book = new Book(nextBookId, title, author, false);

        books.add(book);

        System.out.println("Book added successfully!");
        System.out.println("Assigned Book ID: " + nextBookId);

        nextBookId++;

        saveBooks();
    }

    // Display all books
    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n===== ALL BOOKS =====");

        for (Book book : books) {
            book.displayBook();
        }
    }

    // Search by complete word in title or author
    public void searchBook(String keyword) {

        boolean found = false;

        if (keyword.trim().isEmpty()) {
            System.out.println("Please enter a search word.");
            return;
        }

        for (Book book : books) {

            String[] titleWords =
                    book.getTitle().split("[^\\p{L}\\p{N}]+");

            String[] authorWords =
                    book.getAuthor().split("[^\\p{L}\\p{N}]+");

            boolean matches = false;

            for (String word : titleWords) {
                if (word.equalsIgnoreCase(keyword)) {
                    matches = true;
                    break;
                }
            }

            if (!matches) {
                for (String word : authorWords) {
                    if (word.equalsIgnoreCase(keyword)) {
                        matches = true;
                        break;
                    }
                }
            }

            if (matches) {
                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    // Find a book using its ID
    private Book findBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId) {
                return book;
            }
        }

        return null;
    }

    // Issue a book
    public void issueBook(int bookId) {

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found.");
        }
        else if (book.isIssued()) {
            System.out.println("Book is already issued.");
        }
        else {
            book.issueBook();
            saveBooks();
            System.out.println("Book issued successfully!");
        }
    }

    // Return a book
    public void returnBook(int bookId) {

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found.");
        }
        else if (!book.isIssued()) {
            System.out.println("This book has not been issued.");
        }
        else {
            book.returnBook();
            saveBooks();
            System.out.println("Book returned successfully!");
        }
    }

    // Display currently issued books
    public void viewIssuedBooks() {

        boolean found = false;

        System.out.println("\n===== ISSUED BOOKS =====");

        for (Book book : books) {

            if (book.isIssued()) {
                book.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books are currently issued.");
        }
    }

    // Remove a book
    public void removeBook(int bookId) {

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found.");
        }
        else if (book.isIssued()) {
            System.out.println("Cannot remove an issued book.");
        }
        else {
            books.remove(book);
            saveBooks();
            System.out.println("Book removed successfully!");
        }
    }

    // Save books to a text file
    private void saveBooks() {

        try {

            Files.createDirectories(Paths.get("data"));

            PrintWriter writer = new PrintWriter(new FileWriter(DATA_FILE));

            for (Book book : books) {

                writer.println(
                    book.getBookId() + "|" +
                    book.getTitle() + "|" +
                    book.getAuthor() + "|" +
                    book.isIssued()
                );
            }

            writer.close();

        }
        catch (IOException e) {
            System.out.println("Error saving book data.");
        }
    }

    // Load previously saved books
    private void loadBooks() {

        File file = new File(DATA_FILE);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", 4);

                if (data.length == 4) {

                    int id = Integer.parseInt(data[0]);
                    String title = data[1];
                    String author = data[2];
                    boolean issued = Boolean.parseBoolean(data[3]);

                    Book book = new Book(id, title, author, issued);

                    books.add(book);

                    if (id >= nextBookId) {
                        nextBookId = id + 1;
                    }
                }
            }

        }
        catch (IOException | NumberFormatException e) {
            System.out.println("Error loading book data.");
        }
    }
}
