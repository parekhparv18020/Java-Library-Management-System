import java.util.*;
import java.io.*;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();
    private final String FILE_NAME = "books.txt";

    public Library() {
        loadBooks();
    }

    public void addBook(Book book) {
        books.add(book);
        saveBooks();
        System.out.println("Book added successfully");
    }

    public void showBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available");
            return;
        }

        for (Book b : books) {
            b.displayBook();
        }
    }

    public void searchBook(int id) {

        for (Book b : books) {
            if (b.getId() == id) {
                b.displayBook();
                return;
            }
        }

        System.out.println("Book not found");
    }

    public void issueBook(int id) {

        for (Book b : books) {

            if (b.getId() == id) {

                if (!b.isIssued()) {
                    b.issueBook();
                    saveBooks();
                    System.out.println("Book issued");
                } else {
                    System.out.println("Book already issued");
                }

                return;
            }
        }

        System.out.println("Book not found");
    }

    public void returnBook(int id) {

        for (Book b : books) {

            if (b.getId() == id) {

                if (b.isIssued()) {
                    b.returnBook();
                    saveBooks();
                    System.out.println("Book returned");
                } else {
                    System.out.println("Book was not issued");
                }

                return;
            }
        }

        System.out.println("Book not found");
    }

    private void saveBooks() {

        try {
            PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME));

            for (Book b : books) {
                pw.println(b.toFileString());
            }

            pw.close();

        } catch (Exception e) {
            System.out.println("Error saving books");
        }
    }

    private void loadBooks() {

        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = br.readLine()) != null) {

                String parts[] = line.split(",");

                int id = Integer.parseInt(parts[0]);
                String title = parts[1];
                String author = parts[2];
                boolean issued = Boolean.parseBoolean(parts[3]);

                books.add(new Book(id, title, author, issued));
            }

            br.close();

        } catch (Exception e) {
            System.out.println("No previous data found");
        }
    }
}