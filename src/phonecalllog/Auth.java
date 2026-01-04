package phonecalllog;

import java.util.Scanner;

public class Auth {
    private static final User[] users = {
            new User("admin", "admin123"),
            new User("aarthi", "pass123")
    };

    public static boolean login() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n===== LOGIN =====");
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        for (User u : users) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                System.out.println("Login successful! Welcome, " + username + "!");
                return true;
            }
        }
        System.out.println("Invalid credentials. Try again.");
        return false;
    }
}

