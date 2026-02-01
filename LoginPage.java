package backend;

import java.util.List;
import java.util.Scanner;

public class LoginPage {
    private DataManager dm;
    private Customer currentCustomer;
    private ServiceWorker currentWorker;
    private Scanner sc = new Scanner(System.in);

    public LoginPage(DataManager dm) {
        this.dm = dm;
    }

    public Customer getCurrentCustomer() {
        return currentCustomer;
    }

    public void setCurrentCustomer(Customer currentCustomer) {
        this.currentCustomer = currentCustomer;
    }

    public ServiceWorker getCurrentWorker() {
        return currentWorker;
    }

    public void setCurrentWorker(ServiceWorker currentWorker) {
        this.currentWorker = currentWorker;
    }

    private City selectCity() {
        System.out.println("Select City:");
        int i = 1;
        for(City c: City.values()) {
            System.out.println(i++ + ") " + c);
        }
        int ch =0;
        while(true){
            try{
                ch = Integer.parseInt(sc.nextLine());
                if(ch>=1 && ch<=City.values().length){
                    break;
                }
                else{
                    System.out.println("Invalid input. Please enter valid choice.");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Invalid input. Please enter valid choice.");
            }
        }
        return City.values()[ch-1];
    }

    private String selectTown(City city) {
        System.out.println("Select Town for " + city + ":");
        String[] towns = city.getTowns();
        for(int i=0;i<towns.length;i++){
            System.out.println((i+1) + ") " + towns[i]);
        }
        int ch = 0;
        while(true){
            try{
                ch = Integer.parseInt(sc.nextLine());
                if(ch>=1 && ch<= towns.length){
                    break;
                }
                else{
                    System.out.println("Invalid choice. Please enter a valid choice.");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Invalid choice. Please enter a valid choice.");
            }
        }
        return towns[ch-1];
    }

    public void registerUser() {
        System.out.println("Register as: 1) Customer 2) Worker");
        int ch =0;
        while(true){
            try{
                ch = Integer.parseInt(sc.nextLine());
                if(ch == 1 || ch == 2){
                    break;
                }
                else{
                    System.out.println("Enter valid choice!");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Invalid choice! Please enter valid choice.");
            }
        }
        if(ch==1) {
            registerCustomer();
        } else {
            registerWorker();
        }
    }

    private void registerCustomer() {
        String name;
        while(true) {
            System.out.print("Name: ");
            name = sc.nextLine().trim();
            if(!name.isEmpty()){
                break;
            }
            else{
                System.out.println("Please enter name.");
            }
        }
        String email;
        while(true) {
            System.out.print("Email: ");
            email = sc.nextLine().trim();
            if(!email.isEmpty()){
                break;
            }
            else{
                System.out.println("Please enter your valid email");
            }
        }
        String pass;
        while(true) {
            System.out.print("Password: ");
            pass = sc.nextLine();
            if(!pass.isEmpty()){
                break;
            }
            else{
                System.out.println("ENTER PASSWORD!");
            }
        }
        String addr;
        while(true) {
            System.out.print("Address: ");
            addr = sc.nextLine();
            if(!addr.isEmpty()){
                break;
            }
            else{
                System.out.println("Enter your address");
            }
        }
        City city = selectCity();
        String town = selectTown(city);

        Customer c = new Customer(name, email, pass, addr, city, town);
        dm.addCustomer(c);
        System.out.println("Customer Registered.");
    }

    private void registerWorker() {
        String name;
        while(true){
            System.out.print("Name: ");
            name = sc.nextLine();
            if(!name.isEmpty()){
                break;
            }
            else{
                System.out.println("Please enter your name");
            }
        }
        String email;
        while(true) {
            System.out.print("Email: ");
            email = sc.nextLine().trim();
            if(!email.isEmpty()){
                break;
            }
            else{
                System.out.println("Please enter your email");
            }
        }
        String pass;
        while(true) {
            System.out.print("Password: ");
            pass = sc.nextLine();
            if(!pass.isEmpty()){
                break;
            }
            else{
                System.out.println("ENTER PASSWORD!");
            }
        }
        String addr;
        while(true) {
            System.out.print("Address: ");
            addr = sc.nextLine();
            if(!addr.isEmpty()){
                break;
            }
            else{
                System.out.println("Enter your address");
            }
        }
        City city = selectCity();
        String town = selectTown(city);

        int ch;
        System.out.println("Service Type: 1) ELECTRICIAN 2) PLUMBER 3) CARPENTER 4) MECHANIC 5) MISTRI");
        while(true){
            try{
                ch = Integer.parseInt(sc.nextLine());
                if(ch>=1 && ch<=5){
                    break;
                }
                else{
                    System.out.println("Invalid choice. Please enter a valid choice.");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Invalid choice. Please enter a valid choice.");
            }
        }
        ServiceType type = ServiceType.values()[ch-1];

        System.out.print("Hourly Rate: ");
        double rate;
        while(true){
            try{
                rate = Double.parseDouble(sc.nextLine());
                if(rate>0) {
                    break;
                }
            }
            catch(NumberFormatException e){
                System.out.println("Please enter valid information.");
            }
        }

        int exp;
        System.out.print("Years Exp: ");
        while(true){
            try{
                exp = Integer.parseInt(sc.nextLine());
                if(exp>=0){
                    break;
                }
            }
            catch(NumberFormatException e){
                System.out.println("Please enter valid information.");
            }
        }

        ServiceWorker w = new ServiceWorker(name,email,pass,addr,city,town,type,rate,exp);
        dm.addWorker(w);
        System.out.println("Worker Registered.");
    }

    public void login() {
        String email;
        while(true) {
            System.out.print("Email: ");
            email = sc.nextLine().trim();
            if(!email.isEmpty()){
                break;
            }
            else{
                System.out.println("Please enter your email");
            }
        }
        String pass;
        while(true) {
            System.out.print("Password: ");
            pass = sc.nextLine().trim();
            if(!pass.isEmpty()){
                break;
            }
            else{
                System.out.println("ENTER PASSWORD!");
            }
        }

        Customer c = dm.findCustomer(email);
        if(c!=null && c.getPassword().equals(pass)) {
            currentCustomer=c;
            runCustomerMenu();
            return;
        }

        ServiceWorker w = dm.findWorker(email);
        if(w!=null && w.getPassword().equals(pass)) {
            currentWorker=w;
            runWorkerMenu();
            return;
        }

        System.out.println("Login Failed");
    }

    private void runCustomerMenu() {
        int ch;
        while(true) {
            System.out.println("1) Book Service 2) View My History 3) Logout");
            while (true) {
                try {
                    ch = Integer.parseInt(sc.nextLine());
                    if (ch >= 1 && ch <= 3) {
                        break;
                    } else {
                        System.out.println("Invalid choice. Please enter a valid choice.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid choice. Please enter a valid choice");
                }
            }
            if (ch == 1) {
                bookService();
            } else if (ch == 2) {
                viewCustomerHistory();
            } else {
                return;
            }
        }
    }

    private void runWorkerMenu() {
        int ch;
        while(true) {
            System.out.println("1) View Assigned Requests 2) Complete a Request 3) Logout");
            while(true) {
                try {
                    ch = Integer.parseInt(sc.nextLine());
                    if(ch>=1 && ch<=3){
                        break;
                    }
                    else{
                        System.out.println("Please enter valid choice");
                    }
                }
                catch(NumberFormatException e){
                    System.out.println("Invalid choice. Please enter valid choice.");
                }
            }
            if(ch==1) {
                viewWorkerHistory();
            }
            else if(ch==2) {
                completeRequest();
            }
            else {
                System.out.println("Logging out");
                return;
            }
        }
    }

    public void bookService() {
        int ch;
        System.out.println("Select Service Type: 1) ELECTRICIAN 2) PLUMBER 3) CARPENTER 4) MECHANIC 5) MISTRI");
        while(true) {
            try {
                ch = Integer.parseInt(sc.nextLine());
                if (ch >= 1 && ch <= 5) {
                    break;
                } else {
                    System.out.println("Enter a valid choice.");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Enter a valid choice.");
            }
        }
        ServiceType type = ServiceType.values()[ch-1];
        City city = currentCustomer.getCity();

        List<ServiceWorker> workers = dm.findWorkersByCityAndType(city, type);
        if(workers.isEmpty()) {
            System.out.println("No worker available in your city for this service.");
            return;
        }

        System.out.println("Available Workers:");
        for(int i=0;i<workers.size();i++){
            ServiceWorker w = workers.get(i);
            System.out.println((i+1)+") "+w.getName()+" | Rate: "+w.getHourlyRate()+" | Exp: "+w.getExperienceYears()+" yrs | Town: "+w.getTown());
        }
        System.out.print("Select worker by number: ");
        int choice;
        while(true) {
            try {
                choice = Integer.parseInt(sc.nextLine());
                if (choice>=1 && choice<=workers.size()) {
                    break;
                }
                else{
                    System.out.println("Please enter a valid choice.");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Please enter a valid choice.");
            }
        }
        ServiceWorker chosen = workers.get(choice-1);

        System.out.print("Enter Date (yyyy-mm-dd): ");
        String date = sc.nextLine();
        System.out.print("Enter Time (hh:mm): ");
        String time = sc.nextLine();
        double hrs;
        while(true){
            System.out.print("Enter number of hours: ");
            try {
                hrs = Double.parseDouble(sc.nextLine());
                if (hrs >0){
                    break;
                }
                else{
                    System.out.println("Hours can not be less than zero");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Invalid input. Please enter valid input.");
            }
        }

        ServiceRequest r = new ServiceRequest(currentCustomer, chosen, type, date, time, hrs);
        dm.addRequest(r);
        System.out.println("Service Booked. Cost: " + r.getPayment().getAmount());
    }

    private void viewCustomerHistory() {
        for(ServiceRequest r: currentCustomer.getHistory())
            System.out.println(r);
    }

    private void viewWorkerHistory() {
        for(ServiceRequest r: currentWorker.getHistory())
            System.out.println(r);
    }

    private void completeRequest() {
        System.out.println("Enter customer email for completion:");
        String ce = sc.nextLine().trim();
        for(ServiceRequest r: dm.getRequests()){
            if(r.getWorker().equals(currentWorker) && r.getCustomer().getEmail().equalsIgnoreCase(ce) && !r.isCompleted()){
                int rating;
                while(true) {
                    try {
                        System.out.println("Enter rating 1-5 for worker:");
                        rating = Integer.parseInt(sc.nextLine());
                        if(rating >=1 && rating <=5){
                            break;
                        }
                        else{
                            System.out.println("Error. Enter valid rating.");
                        }
                    }
                    catch(NumberFormatException e){
                        System.out.println("Error. Enter valid rating.");
                    }
                }
                r.complete(rating);
                System.out.println("Request Completed. Payment done. Rating saved.");
                return;
            }
        }
        System.out.println("No matching pending request");
    }

    public boolean login(String email, String password) {
        Customer c = dm.findCustomer(email);
        if (c != null && c.getPassword().equals(password)) {
            currentCustomer = c;
            return true;
        }

        ServiceWorker w = dm.findWorker(email);
        if (w != null && w.getPassword().equals(password)) {
            currentWorker = w;
            return true;
        }

        return false;
    }

    public void logout() {
        currentCustomer = null;
        currentWorker = null;
    }
}
