public abstract class Person {

    private String name;
    private int id;
    private String contact;
    private Address address;

    public Person(String name, int id, String contact, Address address) {
        this.name = name;
        this.id = id;
        this.contact = contact;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getContact() {
        return contact;
    }

    public Address getAddress() {
        return address;
    }

    public abstract String getRole();

    public void displayPerson() {
        System.out.println("Name    : " + name);
        System.out.println("ID      : " + id);
        System.out.println("Contact : " + contact);
        System.out.println("Address : " + address);
        System.out.println("Role    : " + getRole());
    }
}
