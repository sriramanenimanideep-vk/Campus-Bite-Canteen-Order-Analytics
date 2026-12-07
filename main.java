import java.util.Scanner;

public class main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n");
            System.out.println("==============================================");
            System.out.println("          DSA CANTEEN MANAGEMENT SYSTEM");
            System.out.println("==============================================");
            System.out.println();
            System.out.println("  1. Catch Double Charges");
            System.out.println("  2. Combo Builder");
            System.out.println("  3. Revenue Between Two Times");
            System.out.println("  4. Find the Lunch Rush");
            System.out.println("  5. Orders in Time Slot");
            System.out.println("  6. Counter Queue Simulation");
            System.out.println();
            System.out.println("  0. Exit");
            System.out.println("==============================================");

            System.out.print("\nEnter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
                System.out.print("Enter your choice: ");
            }

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nOpening Catch Double Charges...");
                    break;

                case 2:
                    System.out.println("\nOpening Combo Builder...");
                    break;

                case 3:
                    System.out.println("\nOpening Revenue Between Two Times...");
                    break;

                case 4:
                    System.out.println("\nOpening Find the Lunch Rush...");
                    break;

                case 5:
                    System.out.println("\nOpening Orders in Time Slot...");
                    break;

                case 6:
                    System.out.println("\nOpening Counter Queue Simulation...");
                    break;

                case 0:
                    System.out.println("\nThank you for using the system!");
                    break;

                default:
                    System.out.println("\nInvalid choice! Please select 0-6.");
            }

        } while (choice != 0);

        sc.close();
    }
}
