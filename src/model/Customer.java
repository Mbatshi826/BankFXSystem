package model;

public class Customer {
    private long id;
    private String firstName;
    private String lastName;
    private String address;
    private String password;

    public Customer(long id, String firstName, String lastName, String address, String password) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.password = password;
    }

    public Customer(String firstName, String lastName, String address, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.password = password;
    }

    // Getters and Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getAddress() { return address; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean verifyPassword(String inputPassword) {
        return this.password != null && this.password.equals(inputPassword);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }
}
