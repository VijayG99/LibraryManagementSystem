import java.lang.reflect.Member;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner =
            new Scanner(System.in);

    private static final Library library =
            new Library("LibraTrack Central Library");

    private static Person currentMember = null;

    public static void main(String[] args) {

        loadSampleData();

        showWelcome();

        login();

        boolean running = true;

        while (running) {

            try {

                displayMainMenu();

                int choice =
                        readInt("Enter choice: ");

                switch (choice) {

                    case 1:
                        searchBookMenu();
                        break;

                    case 2:
                        borrowBookMenu();
                        break;

                    case 3:
                        viewHistoryMenu();
                        break;

                    case 4:
                        returnBookMenu();
                        break;

                    case 5:
                        library.displayAllBooks();
                        break;

                    case 6:
                        viewFineMenu();
                        break;

                    case 7:if (isLibrarian())
                        addBookMenu();
                        break;

                    case 8:if (isLibrarian())
                        registerStudentMenu();
                        break;

                    case 9:if (isLibrarian())
                        registerLibrarianMenu();
                         break;

                    case 10:if (isLibrarian())
                            removeBookMenu();
                            break;

                    case 11:if (isLibrarian())
                            waiveFineMenu();
                            break;

                    case 12:if (isLibrarian())
                            library.displayMembers();
                            break;

                    case 13:if (isLibrarian())
                            library.displayLibraryReport();
                            break;

                    case 14:if (isLibrarian())
                            library.displaySystemInfo();
                            break;

                    case 15:
                        System.out.println("Logged out");
                        login();
                        break;


                    case 0:
                        running = false;
                        System.out.println(
                                "\nThank you for using LibraTrack."
                        );
                        break;

                    default:
                        System.out.println(
                                "Invalid choice. "
                                        + "Please try again."
                        );
                }

            } catch (InvalidISBNException e) {

                System.out.println(
                        "Invalid ISBN: "
                                + e.getMessage()
                );

            } catch (BookNotFoundException e) {

                System.out.println(
                        "Book error: "
                                + e.getMessage()
                );

            } catch (MemberLimitExceededException e) {

                System.out.println(
                        "Member error: "
                                + e.getMessage()
                );

            } catch (Exception e) {

                System.out.println(
                        "Unexpected error: "
                                + e.getMessage()
                );

            } finally {

                System.out.println(
                        "\nOperation completed."
                );
            }
        }

        scanner.close();
    }

    private static void showWelcome() {

        System.out.println(
                "\n=============================="
        );

        System.out.println(
                "         LIBRATRACK"
        );

        System.out.println(
                "   Library Management System"
        );

        System.out.println(
                "=============================="
        );
    }

    private static void displayMainMenu() {

        System.out.println(
                "\n========== LibraTrack =========="
        );
        if(!(currentMember instanceof Librarian)) {

            System.out.println(
                    "1. Search Book"
            );

            System.out.println(
                    "2. Borrow Book"
            );

            System.out.println(
                    "3. View Borrow History"
            );

            System.out.println(
                    "4. Return Book"
            );

            System.out.println(
                    "5. View All Books"
            );


            System.out.println(
                    "6. View My Fines"
            );
        }

        if (currentMember instanceof Librarian) {
            System.out.println(
                    "7. Librarian: Add Book"
            );

            System.out.println(
                    "8. Librarian: Register Student"
            );

            System.out.println(
                    "9. Librarian: Register Librarian"
            );

            System.out.println(
                    "10.Librarian: Remove Book"
            );

            System.out.println(
                    "11.Librarian: Waive Fine"
            );

            System.out.println(
                    "12.Librarian:View All Members"
            );

            System.out.println(
                    "13.Librarian:Library Report"
            );

            System.out.println(
                    "14.Librarian:System Info"
            );
        }
        System.out.println(
                "15.logOut"
        );

        System.out.println(
                "0. Exit"
        );

        System.out.println(
                "=============================="
        );
    }

    private static void searchBookMenu() {

        System.out.println(
                "\n===== Search Book ====="
        );

        System.out.println(
                "1. Search by title"
        );

        System.out.println(
                "2. Search by author"
        );

        int choice =
                readInt("Enter choice: ");

        if (choice == 1) {

            String title =
                    readString("Enter title: ");

            Book[] results =
                    library.searchBook(title);

            library.displaySearchResults(results);

        } else if (choice == 2) {

            String author =
                    readString("Enter author: ");

            System.out.println(
                    "Exact author match? (true/false)"
            );

            boolean exact =
                    readBoolean();

            Book[] results =
                    library.searchBook(
                            author,
                            exact
                    );

            library.displaySearchResults(results);

        } else {

            System.out.println(
                    "Invalid search option."
            );
        }
    }

    private static void borrowBookMenu()
            throws BookNotFoundException {

        System.out.println(
                "\n===== Borrow Book ====="
        );

        String isbn =
                readString("Enter ISBN: ");

        int memberId =
                readInt("Enter member ID: ");

        int durationDays;
        while (true) {
            durationDays = readInt("Enter duration in days : ");
            if (durationDays > 0 && durationDays <= 30) {
                break; // Valid input
            }
            System.out.println("Invalid duration! Loan period must be between 1 and 30 days.");
        }

        library.borrowBook(
                isbn,
                memberId,
                durationDays
        );
    }

    private static void returnBookMenu()
            throws BookNotFoundException {

        System.out.println(
                "\n===== Return Book ====="
        );

        String isbn =
                readString("Enter ISBN: ");

        int memberId =
                readInt("Enter member ID: ");

        int overdueDays =
                readInt(
                        "Enter overdue days "
                                + "(0 if not overdue): "
                );

        library.returnBook(
                isbn,
                memberId,
                overdueDays
        );
    }

    private static void viewFineMenu() {

        System.out.println(
                "\n===== View Fine ====="
        );

        int memberId =
                readInt("Enter member ID: ");

        library.viewFine(memberId);
    }

    private static void addBookMenu()
            throws InvalidISBNException {

        System.out.println(
                "\n===== Add Book ====="
        );

        String isbn =
                readString("Enter ISBN: ");

        String title =
                readString("Enter title: ");

        String author =
                readString("Enter author: ");

        Book book =
                new Book(
                        isbn,
                        title,
                        author
                );

        library.addBook(book);

        System.out.println(
                "Book added successfully."
        );
    }

    private static void registerStudentMenu()
            throws MemberLimitExceededException {

        System.out.println(
                "\n===== Register Student ====="
        );

        String name =
                readString("Enter name: ");

        int id =
                readInt("Enter student ID: ");

        String contact =
                readString("Enter contact: ");

        Address address =
                readAddress();

        Student student =
                new Student(
                        name,
                        id,
                        contact,
                        address
                );

        library.registerMember(student);
    }

    private static void registerLibrarianMenu()
            throws MemberLimitExceededException {

        System.out.println(
                "\n===== Register Librarian ====="
        );

        String name =
                readString("Enter name: ");

        int id =
                readInt("Enter librarian ID: ");

        String contact =
                readString("Enter contact: ");

        Address address =
                readAddress();

        Librarian librarian =
                new Librarian(
                        name,
                        id,
                        contact,
                        address
                );

        library.registerMember(librarian);
    }

    private static void removeBookMenu()
            throws BookNotFoundException {

        System.out.println(
                "\n===== Remove Book ====="
        );

        String isbn =
                readString("Enter ISBN: ");

        library.removeBook(isbn);
    }

    private static void waiveFineMenu() {

        System.out.println(
                "\n===== Waive Fine ====="
        );

        int memberId =
                readInt("Enter student ID: ");

        library.waiveFine(memberId);
    }

    private static void viewHistoryMenu() {

        System.out.println(
                "\n===== Borrow History ====="
        );

        int memberId =
                readInt("Enter member ID: ");

        library.viewBorrowHistory(memberId);
    }

    private static Address readAddress() {

        System.out.println("\nEnter Address");

        String city =
                readString("City: ");

        String state =
                readString("State: ");

        String pincode =
                readString("Pincode: ");

        return new Address(
                city,
                state,
                pincode
        );
    }

    private static String readString(String message) {

        System.out.print(message);

        return scanner.nextLine().trim();
    }

    private static int readInt(String message) {

        while (true) {

            try {

                System.out.print(message);

                String input =
                        scanner.nextLine().trim();

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number."
                );
            }
        }
    }

    private static boolean readBoolean() {

        while (true) {

            String input =
                    scanner.nextLine()
                            .trim()
                            .toLowerCase();

            if (input.equals("true")) {
                return true;
            }

            if (input.equals("false")) {
                return false;
            }

            System.out.println(
                    "Please enter true or false."
            );
        }
    }

    private  static  void login(){
        System.out.println("\n========== LOGIN ==========");
        int id = readInt(("Enter You Member ID to log In: "));

        currentMember = library.findMember(id);

        if (currentMember == null){
            System.out.println("Member not found! Logged in as a Guest");
        }else{
            System.out.println("Welcome, "+currentMember.getName()+"" +
                    "[" + currentMember.getClass().getSimpleName() +"]");
        }
    }

    private static  boolean isLibrarian() {

        if (currentMember instanceof Librarian) {

            return true;
        }
        System.out.println("\n" +
                "[ACCESS DENIED] This action requires Librarian privileges.");
        return false;
    }
    private static void loadSampleData() {

        try {

            Book book1 =
                    new Book(
                            "ISBN101",
                            "Java Programming",
                            "James Gosling"
                    );

            Book book2 =
                    new Book(
                            "ISBN102",
                            "Object Oriented Programming",
                            "Robert Martin"
                    );

            Book book3 =
                    new Book(
                            "ISBN103",
                            "Core Java",
                            "Herbert Schildt"
                    );

            library.addBooks(
                    book1,
                    book2,
                    book3
            );

            Address studentAddress1 =
                    new Address(
                            "Bengaluru",
                            "Karnataka",
                            "560001"
                    );
            Address studentAddress2 =
                    new Address(
                            "Mysore",
                            "Karnataka",
                            "57001"
                    );

            Student student1 =
                    new Student(
                            "Shriganesh",
                            101,
                            "8698892002",
                            studentAddress1
                    );
            Student student2 =
                    new Student(
                            "Ravi",
                            102,
                            "9778543210",
                            studentAddress2
                    );

            library.registerMember(student1);
            library.registerMember(student2);

            Address librarianAddress =
                    new Address(
                            "Mysuru",
                            "Karnataka",
                            "570001"
                    );

            Librarian librarian1 =
                    new Librarian(
                            "Piyush",
                            201,
                            "9898989898",
                            librarianAddress
                    );
            Librarian librarian2 =
                    new Librarian(
                            "Praveen",
                            202,
                            "898989898",
                            librarianAddress
                    );


            library.registerMember(librarian1);
            library.registerMember(librarian2);

        } catch (Exception e) {

            System.out.println(
                    "Sample data loading failed: "
                            + e.getMessage()
            );
        }
    }
}