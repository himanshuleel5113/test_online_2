package onlinetest2;

import java.util.ArrayList;

class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public Library() {
        books.add(new Book(1, "Java", "Suman Sir", true));
        books.add(new Book(2, "OOP", "SUMAN SIR", true));
        books.add(new Book(3, "DSA", "Mark", true));
        books.add(new Book(4, "OS", "ATCS", true));
        books.add(new Book(5, "DBMS", "RDJ", true));
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully.");
    }
    public void issueBook(int bookId) throws LibraryException {
        Book book = findBook(bookId);

        if (!book.isAvailable()) {
            throw new LibraryException("Book is already issued.");
        }

        book.setAvailable(false);
        System.out.println("Book issued successfully.");
    }

    public void returnBook(int bookId) throws LibraryException {
        Book book = findBook(bookId);

        if (book.isAvailable()) {
            throw new LibraryException("Invalid ");
        }

        book.setAvailable(true);
        System.out.println("Book returned successfully.");
    }

    public void displayAvailableBooks() {
        System.out.println("\nAvailable Books:");
        for (Book book : books) {
            if (book.isAvailable()) {
                System.out.println(book);
            }
        }
    }

    private Book findBook(int bookId) throws LibraryException {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        throw new LibraryException("Book not found.");
    }
}