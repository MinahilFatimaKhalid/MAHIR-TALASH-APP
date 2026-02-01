package backend;

public class ServiceRequest {
    private Customer customer;
    private ServiceWorker worker;
    private ServiceType type;
    private String date;
    private String time;
    private double hours;
    private Payment payment;
    private boolean completed;
    private int rating;

    public ServiceRequest(Customer customer, ServiceWorker worker, ServiceType type,
                          String date, String time, double hours) {
        this.customer = customer;
        this.worker = worker;
        this.type = type;
        this.date = date;
        this.time = time;
        this.hours = hours;
        this.payment = new Payment(hours * worker.getHourlyRate());
        this.completed = false;
        this.rating = 0;
    }

    public Customer getCustomer() {
        return customer;
    }
    public ServiceWorker getWorker() {
        return worker;
    }
    public ServiceType getType() {
        return type;
    }
    public String getDate() {
        return date;
    }
    public String getTime() {
        return time;
    }
    public boolean isCompleted() {
        return completed;
    }
    public Payment getPayment() {
        return payment;
    }
    public int getRating() {
        return rating;
    }

    public void complete(int rating) {
        this.completed = true;
        this.rating = rating;
        payment.markPaidCash();
    }

    @Override
    public String toString() {
        return "Request: " + type +
                " | Customer: " + customer.getName() +
                " | Worker: " + worker.getName() +
                " | Date: " + date + " | Time: " + time +
                " | Cost: " + payment.getAmount() +
                " | Completed: " + completed +
                " | Rating: " + rating;
    }
}
