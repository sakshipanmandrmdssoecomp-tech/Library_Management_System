import java.util.*;

public class Library {
    private List<Book> books = new ArrayList<>();
    private List<User> users = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void addUser(User user) {
        users.add(user);
    }

    public User findUserById(int userId) {
        for (User user : users) {
            if (user.getUserId() == userId) return user;
        }
        return null;
    }

    public void issueBook(int bookId, int userId) {
        Book book = findBookById(bookId);
        User user = findUserById(userId);

        if (book == null || user == null) {
            System.out.println("Invalid book or user ID.");
            return;
        }

        if (!book.isIssued()) {
            book.issueTo(user);
            System.out.println("Book '" + book.getTitle() + "' issued to " + user.getName());
        } else {
            System.out.println("Book already issued to " + book.getIssuedTo().getName());
        }
    }

    public void returnBook(int bookId) {
        Book book = findBookById(bookId);
        if (book != null && book.isIssued()) {
            System.out.println("Book '" + book.getTitle() + "' returned by " + book.getIssuedTo().getName());
            book.returnBook();
        } else {
            System.out.println("Book not found or not issued.");
        }
    }

    public void showBooks() {
        for (Book book : books) {
            System.out.println(book);
        }
    }

    private Book findBookById(int bookId) {
        for (Book book : books) {
            if (book.getId() == bookId) return book;
        }
        return null;
    }
}