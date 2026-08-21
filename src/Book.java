public class Book implements Finable {

    private String isbn;
    private String title;
    private String author;
    private boolean available;
    private Person borrowedBy;

    private static  int bookCount = 0;

    public Book(String isbn,String title,String author){

        validateISBN(isbn);

        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.available = true;
        this.borrowedBy = null;

        bookCount++;
    }

    private void validateISBN(String isbn) {

        if (isbn == null || isbn.trim().isEmpty()) {
            throw new InvalidISBNException(
                    "ISBN cannot be empty."
            );
        }

        if (isbn.trim().length() < 3) {
            throw new InvalidISBNException(
                    "ISBN must contain at least 3 characters."
            );
        }
    }


    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return available;
    }

    public Person getBorrowedBy() {
        return borrowedBy;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void setBorrowedBy(Person borrowedBy) {
        this.borrowedBy = borrowedBy;
    }

    public static int getBookCount() {
        return bookCount;
    }

    @Override
    public double calculateFine(int overdueDays) {

        if (overdueDays <= 0) {
            return 0.0;
        }

        return overdueDays * 5.0;
    }

    public void displayBook() {
        System.out.println("ISBN       : " + isbn);
        System.out.println("Title      : " + title);
        System.out.println("Author     : " + author);
        System.out.println("Available  : " + available);
        System.out.println("Status    : "
                + (available ? "Available" : "Borrowed"));

        if (!available && borrowedBy != null) {
            System.out.println("Borrowed By: "
                    + borrowedBy.getName());
        }
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Book)) {
            return false;
        }

        Book other = (Book) obj;

        return this.isbn.equals(other.isbn);
    }

    @Override
    public int hashCode() {
        return isbn.hashCode();
    }


    private static void showSystemInfo() {

        System.out.println();
        System.out.println("===== System Info =====");

        System.out.println("Book objects created: "
                + Book.getBookCount());

        System.out.println();
        System.out.println("Memory concept:");
        System.out.println("- Book objects are created in the heap.");
        System.out.println("- Local references are associated with stack frames.");
        System.out.println("- Class information is loaded by the JVM.");
    }


}
