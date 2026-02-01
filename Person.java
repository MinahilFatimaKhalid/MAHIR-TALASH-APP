package backend;

public abstract class Person {
    private String id;
    static int idCounter = 1;
    private String name;
    private String email;
    private String password;
    private String address;
    private City city;
    private String town;

    public Person(String name, String email, String password, String address, City city, String town) {
        this.id = String.format("%03d", idCounter++);
        this.name = name;
        this.email = email;
        this.password = password;
        this.address = address;
        this.city = city;
        this.town = town;
    }

    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getPassword() {
        return password;
    }
    public String getAddress() {
        return address;
    }
    public City getCity() {
        return city;
    }
    public String getTown() {
        return town;
    }

    public abstract void displayInfo();
}
