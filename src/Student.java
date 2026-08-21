public class Student extends Person {

    private double fine;
    private String[] borrowHistory;
    private int historyCount;

    public Student(String name, int id, String contact, Address address) {
        super(name, id, contact, address);

        this.fine = 0.0;
        this.borrowHistory = new String[20];
        this.historyCount = 0;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public double getFine() {
        return fine;
    }

    public void addFine(double amount) {
        if (amount > 0) {
            fine += amount;
        }
    }

    public void waiveFine() {
        fine = 0.0;
    }

    public void addHistory(String record) {

        if (historyCount < borrowHistory.length) {
            borrowHistory[historyCount] = record;
            historyCount++;
        }
    }

    public void displayBorrowHistory() {

        System.out.println("\n===== Borrow History =====");

        if (historyCount == 0) {
            System.out.println("No borrowing history.");
            return;
        }

        for (int i = 0; i < historyCount; i++) {
            System.out.println((i + 1) + ". " + borrowHistory[i]);
        }
    }
}
