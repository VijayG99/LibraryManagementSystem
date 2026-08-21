public class Librarian extends  Person{

    public Librarian(String name, int id, String contact, Address address) {
        super(name, id, contact, address);
    }

    @Override
    public String getRole() {
        return "Librarian";
    }

}
