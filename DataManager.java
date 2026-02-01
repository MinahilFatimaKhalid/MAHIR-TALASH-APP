package backend;

import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private List<Customer> customers = new ArrayList<>();
    private List<ServiceWorker> workers = new ArrayList<>();
    private List<ServiceRequest> requests = new ArrayList<>();

    public void addCustomer(Customer c) {
        customers.add(c);
    }
    public void addWorker(ServiceWorker w) {
        workers.add(w);
    }
    public void addRequest(ServiceRequest r) {
        requests.add(r);
        r.getCustomer().addRequest(r);
        r.getWorker().addRequest(r);
    }

    public List<Customer> getCustomers() {
        return customers;
    }
    public List<ServiceWorker> getWorkers() {
        return workers;
    }
    public List<ServiceRequest> getRequests() {
        return requests;
    }

    public Customer findCustomer(String email) {
        for (Customer c : customers)
            if (c.getEmail().equalsIgnoreCase(email))
                return c;
        return null;
    }

    public ServiceWorker findWorker(String email) {
        for (ServiceWorker w : workers)
            if (w.getEmail().equalsIgnoreCase(email))
                return w;
        return null;
    }

    public List<ServiceWorker> findWorkersByCityAndType(City city, ServiceType type) {
        List<ServiceWorker> list = new ArrayList<>();
        for (ServiceWorker w : workers)
            if (w.getCity() == city && w.getType() == type) list.add(w);
        return list;
    }
}
