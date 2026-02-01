package backend;

import java.util.ArrayList;
import java.util.List;

public class ServiceWorker extends Person {
    private ServiceType type;
    private double hourlyRate;
    private int experienceYears;
    private List<ServiceRequest> history = new ArrayList<>();

    public ServiceWorker(String name, String email, String password, String address, City city, String town,
                         ServiceType type, double hourlyRate, int experienceYears) {
        super(name, email, password, address, city, town);
        this.type = type;
        this.hourlyRate = hourlyRate;
        this.experienceYears = experienceYears;
    }

    public ServiceType getType() {
        return type;
    }
    public double getHourlyRate() {
        return hourlyRate;
    }
    public int getExperienceYears() {
        return experienceYears;
    }

    public void addRequest(ServiceRequest r) {
        history.add(r);
    }
    public List<ServiceRequest> getHistory() {
        return history;
    }

    @Override
    public void displayInfo() {
        System.out.println("Worker: " + getName() + " | " + type + " | Rate: " + hourlyRate +
                " | Exp: " + experienceYears + " yrs | " + getAddress() + ", " + getTown() + ", " + getCity());
    }
}
