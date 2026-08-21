public class Library implements Searchable {

    private String libraryName;

    private Book[] books;
    private Person[] members;

    private int bookCount;
    private int memberCount;

    private static final int MAX_BOOKS = 100;
    private static final int MAX_MEMBERS = 50;

    public Library(String libraryName) {

        this.libraryName = libraryName;

        /*
         * Composition:
         * Library creates and manages these arrays.
         */
        books = new Book[MAX_BOOKS];
        members = new Person[MAX_MEMBERS];

        bookCount = 0;
        memberCount = 0;
    }

    public String getLibraryName() {
        return libraryName;
    }

    /*
     * Varargs method required by Phase 3.
     */
    public void addBooks(Book... newBooks)
            throws InvalidISBNException {

        for (int i = 0; i < newBooks.length; i++) {

            if (newBooks[i] == null) {
                continue;
            }

            if (bookCount >= books.length) {
                System.out.println(
                        "Library book capacity reached."
                );
                return;
            }

            if (containsBook(newBooks[i].getIsbn())) {

                System.out.println(
                        "Duplicate ISBN detected: "
                                + newBooks[i].getIsbn()
                );

                continue;
            }

            books[bookCount] = newBooks[i];
            bookCount++;
        }
    }

    public void addBook(Book book)
            throws InvalidISBNException {

        addBooks(book);
    }

    private boolean containsBook(String isbn) {

        for (int i = 0; i < bookCount; i++) {

            if (books[i].getIsbn().equals(isbn)) {
                return true;
            }
        }

        return false;
    }

    public void removeBook(String isbn)
            throws BookNotFoundException {

        int index = findBookIndex(isbn);

        if (index == -1) {
            throw new BookNotFoundException(
                    "Book with ISBN "
                            + isbn
                            + " was not found."
            );
        }

        if (!books[index].isAvailable()) {
            System.out.println(
                    "Cannot remove a borrowed book."
            );
            return;
        }

        for (int i = index; i < bookCount - 1; i++) {
            books[i] = books[i + 1];
        }

        books[bookCount - 1] = null;
        bookCount--;

        System.out.println("Book removed successfully.");
    }

    private int findBookIndex(String isbn) {

        for (int i = 0; i < bookCount; i++) {

            if (books[i].getIsbn().equalsIgnoreCase(isbn)) {
                return i;
            }
        }

        return -1;
    }

    public Book findBook(String isbn)
            throws BookNotFoundException {

        int index = findBookIndex(isbn);

        if (index == -1) {
            throw new BookNotFoundException(
                    "Book with ISBN "
                            + isbn
                            + " was not found."
            );
        }

        return books[index];
    }

    @Override
    public Book[] searchByTitle(String title) {

        Book[] results = new Book[bookCount];
        int resultCount = 0;

        if (title == null) {
            return results;
        }

        for (int i = 0; i < bookCount; i++) {

            if (books[i].getTitle()
                    .toLowerCase()
                    .contains(title.toLowerCase())) {

                results[resultCount] = books[i];
                resultCount++;
            }
        }

        return results;
    }

    @Override
    public Book[] SearchByAuthor(String author) {

        Book[] results = new Book[bookCount];
        int resultCount = 0;

        if (author == null) {
            return results;
        }

        for (int i = 0; i < bookCount; i++) {

            if (books[i].getAuthor()
                    .toLowerCase()
                    .contains(author.toLowerCase())) {

                results[resultCount] = books[i];
                resultCount++;
            }
        }

        return results;
    }

    /*
     * Overloaded search methods.
     */
    public Book[] searchBook(String title) {
        return searchByTitle(title);
    }

    public Book[] searchBook(
            String author,
            boolean exactMatch) {

        Book[] results = new Book[bookCount];
        int resultCount = 0;

        for (int i = 0; i < bookCount; i++) {

            String bookAuthor =
                    books[i].getAuthor();

            boolean match;

            if (exactMatch) {

                match = bookAuthor.equalsIgnoreCase(author);

            } else {

                match = bookAuthor
                        .toLowerCase()
                        .contains(author.toLowerCase());
            }

            if (match) {
                results[resultCount] = books[i];
                resultCount++;
            }
        }

        return results;
    }

    public void displaySearchResults(Book[] results) {

        boolean found = false;

        for (int i = 0; i < results.length; i++) {

            if (results[i] != null) {

                results[i].displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found.");
        }
    }

    public void registerMember(Person person)
            throws MemberLimitExceededException {

        if (memberCount >= members.length) {

            throw new MemberLimitExceededException(
                    "Maximum member limit reached."
            );
        }

        if (person == null) {
            System.out.println(
                    "Cannot register a null member."
            );
            return;
        }

        if (findMember(person.getId()) != null) {

            System.out.println(
                    "Member ID already exists."
            );
            return;
        }

        members[memberCount] = person;
        memberCount++;

        System.out.println(
                person.getRole()
                        + " registered successfully."
        );
    }

    public Person findMember(int id) {

        for (int i = 0; i < memberCount; i++) {

            if (members[i].getId() == id) {
                return members[i];
            }
        }

        return null;
    }

    public void displayMembers() {

        System.out.println("\n===== Members =====");

        if (memberCount == 0) {
            System.out.println("No members registered.");
            return;
        }

        for (int i = 0; i < memberCount; i++) {

            System.out.println(
                    "\nMember " + (i + 1)
            );

            members[i].displayPerson();
        }
    }

    public void borrowBook(
            String isbn,
            int memberId,
            int durationDays)
            throws BookNotFoundException {

        Book book = findBook(isbn);

        Person member = findMember(memberId);

        if (member == null) {

            System.out.println(
                    "Member not found."
            );

            return;
        }

        if (!book.isAvailable()) {

            System.out.println(
                    "Book is already borrowed."
            );

            return;
        }

        book.setAvailable(false);
        book.setBorrowedBy(member);

        if (member instanceof Student) {

            Student student = (Student) member;

            student.addHistory(
                    "Borrowed: "
                            + book.getTitle()
                            + " [" + book.getIsbn() + "]"
            );
        }

        if (durationDays <= 0 || durationDays > 30) {
            System.out.println("Error: Loan duration cannot exceed 30 days.");
            return;
        }

        System.out.println(
                "Book borrowed successfully by "
                        + member.getName()
        );
    }

    public void returnBook(
            String isbn,
            int memberId,
            int overdueDays)
            throws BookNotFoundException {

        Book book = findBook(isbn);

        Person member = findMember(memberId);

        if (member == null) {

            System.out.println(
                    "Member not found."
            );

            return;
        }

        if (book.isAvailable()) {

            System.out.println(
                    "This book is not currently borrowed."
            );

            return;
        }

        if (book.getBorrowedBy() == null
                || book.getBorrowedBy().getId() != memberId) {

            System.out.println(
                    "This book was not borrowed by this member."
            );

            return;
        }

        double fine = book.calculateFine(overdueDays);

        if (member instanceof Student) {

            Student student = (Student) member;

            if (fine > 0) {

                student.addFine(fine);

                System.out.println(
                        "Overdue fine added: ₹"
                                + fine
                );
            }

            student.addHistory(
                    "Returned: "
                            + book.getTitle()
                            + " ["
                            + book.getIsbn()
                            + "]"
            );
        }

        book.setAvailable(true);
        book.setBorrowedBy(null);

        System.out.println(
                "Book returned successfully."
        );
    }

    public void viewFine(int memberId) {

        Person member = findMember(memberId);

        if (member == null) {

            System.out.println(
                    "Member not found."
            );

            return;
        }

        if (member instanceof Student) {

            Student student = (Student) member;

            System.out.println(
                    "Current fine: ₹"
                            + student.getFine()
            );

        } else {

            System.out.println(
                    "Librarians do not have student fines."
            );
        }
    }

    public void viewBorrowHistory(int memberId) {

        Person member = findMember(memberId);

        if (member == null) {

            System.out.println(
                    "Member not found."
            );

            return;
        }

        if (member instanceof Student) {

            Student student = (Student) member;

            student.displayBorrowHistory();

        } else {

            System.out.println(
                    "Librarian borrowing history "
                            + "is not maintained."
            );
        }
    }

    public void waiveFine(int memberId) {

        Person member = findMember(memberId);

        if (member == null) {

            System.out.println(
                    "Member not found."
            );

            return;
        }

        if (member instanceof Student) {

            Student student = (Student) member;

            student.waiveFine();

            System.out.println(
                    "Fine waived successfully."
            );

        } else {

            System.out.println(
                    "Librarians do not have fines."
            );
        }
    }

    public void displayAllBooks() {

        System.out.println(
                "\n===== All Books ====="
        );

        if (bookCount == 0) {

            System.out.println(
                    "No books available."
            );

            return;
        }

        for (int i = 0; i < bookCount; i++) {
            books[i].displayBook();
        }
    }

    public void displayLibraryReport() {

        StringBuilder report =
                new StringBuilder();

        int availableBooks = 0;
        int borrowedBooks = 0;

        for (int i = 0; i < bookCount; i++) {

            if (books[i].isAvailable()) {
                availableBooks++;
            } else {
                borrowedBooks++;
            }
        }

        report.append("\n");
        report.append("==============================\n");
        report.append("       LIBRARY REPORT\n");
        report.append("==============================\n");

        report.append("Library Name   : ")
                .append(libraryName)
                .append("\n");

        report.append("Total Books    : ")
                .append(bookCount)
                .append("\n");

        report.append("Available Books: ")
                .append(availableBooks)
                .append("\n");

        report.append("Borrowed Books : ")
                .append(borrowedBooks)
                .append("\n");

        report.append("Total Members  : ")
                .append(memberCount)
                .append("\n");

        report.append("==============================");

        System.out.println(report);
    }

    public void displaySystemInfo() {

        System.out.println(
                "\n===== System Information ====="
        );

        System.out.println(
                "Book objects created: "
                        + Book.getBookCount()
        );

        System.out.println(
                "Books currently in library: "
                        + bookCount
        );

        System.out.println(
                "Members currently registered: "
                        + memberCount
        );

        System.out.println("\nMemory explanation:");

        System.out.println(
                "- Book and Person objects are created "
                        + "in heap memory."
        );

        System.out.println(
                "- Local variables and method frames "
                        + "are associated with the stack."
        );

        System.out.println(
                "- Class information is loaded by the JVM."
        );

        System.out.println(
                "- Garbage collection can reclaim "
                        + "objects that are no longer reachable."
        );
    }

    public int getBookCount() {
        return bookCount;
    }

    public int getMemberCount() {
        return memberCount;
    }
}