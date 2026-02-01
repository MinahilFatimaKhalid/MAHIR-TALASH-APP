package backend;

import java.util.ArrayList;
import java.util.List;

public class Customer extends Person {
    private List<ServiceRequest> history = new ArrayList<>();

    public Customer(String name, String email, String password, String address, City city, String town) {
        super(name, email, password, address, city, town);
    }

    public void addRequest(ServiceRequest r) {
        history.add(r);
    }
    public List<ServiceRequest> getHistory() {
        return history;
    }

    @Override
    public void displayInfo() {
        System.out.println("Customer: " + getName() + " | " + getEmail() + " | " + getAddress() + ", " + getTown() + ", " + getCity());

    }
}
