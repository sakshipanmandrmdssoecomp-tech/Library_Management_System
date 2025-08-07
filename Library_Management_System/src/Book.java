public class Book {
    private int id;
    private String title;
    private User issuedTo; // New field

    public Book(int id, String title) {
        this.id = id;
        this.title = title;
        this.issuedTo = null;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public boolean isIssued() { return issuedTo != null; }
    public User getIssuedTo() { return issuedTo; }

    public void issueTo(User user) { this.issuedTo = user; }
    public void returnBook() { this.issuedTo = null; }

    @Override
    public String toString() {
        String status = isIssued() ? "Issued to " + issuedTo.getName() : "Available";
        return "Book ID: " + id + ", Title: " + title + ", Status: " + status;
    }
}