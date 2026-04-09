package onlinetest2;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        try {
            library.displayAvailableBooks();

            library.issueBook(2);
            library.issueBook(2); // Exception

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            library.returnBook(2);
            library.returnBook(2); // Exception

        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }

        library.displayAvailableBooks();
    }
}