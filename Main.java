package backend;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DataManager dm = new DataManager();
        LoginPage lp = new LoginPage(dm);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1) Register  2) Login  3) Exit");
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            int ch;
            try {
                ch = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
                continue;
            }

            if (ch == 1) {
                lp.registerUser();
            }
            else if (ch == 2) {
                lp.login();
            }
            else {
                break;
            }
        }

        sc.close();
        System.out.println("Exiting.");
    }
}
