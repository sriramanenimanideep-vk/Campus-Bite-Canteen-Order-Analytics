import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== CAMPUS BITE =====");
            System.out.println("1. Catch Double Charges");
            System.out.println("2. Recursive Order Processor");
            System.out.println("3. Order Pattern Analyzer");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    OrderFrequencyAnalyzer.run(sc);
                    break;

                case 2:
                    RecursiveOrderProcessor.run(sc);
                    break;

                case 3:
                    OrderPatternAnalyzer.run(sc);
                    break;

                case 0:
                    System.out.println("Thank you for using Campus Bite!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
/*
We created a separate file called Main.java to connect all three modules.

When we run Main.java, it displays a menu with three options:

1. Double Charge Detection
2. Recursive Order Processor
3. Order Pattern Analyzer

The user can select any option, and the corresponding module will run.

We used a switch statement to check the user's choice and call the respective module's run() method.

We also added an exit option to close the application.

**What we used and why:**

- **Main method:** Starting point of our Java application.
- **Scanner:** To get the user's choice.
- **Switch statement:** To select the required module.
- **run() methods:** To execute each module separately.

**Why we created Main.java:**

Instead of running three programs separately, we wanted to connect everything into one application called Campus Bite.
 */