public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        // Add books
        library.addBook(new Book(1, "Java Basics"));
        library.addBook(new Book(2, "SQL Essentials"));

        // Add users
        library.addUser(new User(101, "Sakshi"));
        library.addUser(new User(102, "Amit"));

        // Show books
        library.showBooks();

        // Issue book to Sakshi
        library.issueBook(1, 101);

        // Try issuing same book to Amit
        library.issueBook(1, 102);

        // Return book
        library.returnBook(1);

        // Final status
        library.showBooks();
    }
}