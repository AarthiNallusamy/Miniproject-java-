package phonecalllog;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (!Auth.login()) return;

        CallLogManager manager = new CallLogManager();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=====  PHONE CALL LOG SYSTEM =====");
            System.out.println("1. Add Call");
            System.out.println("2. View Calls");
            System.out.println("3. Update Call Number");
            System.out.println("4. Delete Call");
            System.out.println("5. Search Call");
            System.out.println("6. Sort by Duration");
            System.out.println("7. Sort by Date");
            System.out.println("8. Show Analytics");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Number: ");
                    String number = sc.nextLine();
                    System.out.print("Enter Duration (seconds): ");
                    int duration = sc.nextInt();
                    System.out.print("Is Emergency Contact? (true/false): ");
                    boolean isEmergency = sc.nextBoolean();
                    manager.addCall(new Call(name, number, duration, LocalDateTime.now(), isEmergency));
                    break;
                case 2:
                    manager.viewCalls();
                    break;
                case 3:
                    System.out.print("Enter Old Number: ");
                    String oldNum = sc.nextLine();
                    System.out.print("Enter New Number: ");
                    String newNum = sc.nextLine();
                    manager.updateCall(oldNum, newNum);
                    break;
                case 4:
                    System.out.print("Enter Number to Delete: ");
                    String delNum = sc.nextLine();
                    manager.deleteCall(delNum);
                    break;
                case 5:
                    System.out.print("Enter name or number to search: ");
                    String keyword = sc.nextLine();
                    manager.searchCall(keyword);
                    break;
                case 6:
                    manager.sortCallsByDuration();
                    manager.viewCalls();
                    break;
                case 7:
                    manager.sortCallsByDate();
                    manager.viewCalls();
                    break;
                case 8:
                    manager.showAnalytics();
                    break;
                case 9:
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 9);

        sc.close();
    }
}
