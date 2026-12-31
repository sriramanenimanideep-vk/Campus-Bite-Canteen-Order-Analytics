
import java.util.*;

public class OrderFrequencyAnalyzer {

    public static void run(Scanner sc) {

        HashMap<Integer, ArrayList<Integer>> orders = new HashMap<>();

        while (true) {

            System.out.println("\n--- DOUBLE CHARGE DETECTION ---");
            System.out.println("1. Add Transaction");
            System.out.println("2. View All Transactions");
            System.out.println("3. Check Double Charges");
            System.out.println("0. Back to Main Menu");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Order ID: ");
                    int orderId = sc.nextInt();

                    System.out.print("Enter Transaction ID: ");
                    int transactionId = sc.nextInt();

                    orders.putIfAbsent(orderId, new ArrayList<>());

                    orders.get(orderId).add(transactionId);

                    System.out.println("Transaction stored successfully!");
                    break;

                case 2:

                    System.out.println("\nAll Transactions:");

                    for (int id : orders.keySet()) {

                        for (int txn : orders.get(id)) {

                            System.out.println("Order ID: " + id
                                    + " | Transaction ID: " + txn);
                        }
                    }
                    break;

                case 3:

                    System.out.println("\nDouble Charge Report:");

                    boolean found = false;

                    for (int id : orders.keySet()) {

                        if (orders.get(id).size() > 1) {

                            System.out.println("Order ID: " + id
                                    + " has multiple transactions: "
                                    + orders.get(id));

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No double charges found.");
                    }
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

/*
### Module 1: Double Charge Detection

In this module, we developed a system to identify whether the same canteen order has multiple payment transactions.

First, the user enters an Order ID and a Transaction ID. Our program stores these details using HashMap and ArrayList.

For example:

- Order ID: 101, Transaction ID: 501
- Order ID: 102, Transaction ID: 502
- Order ID: 101, Transaction ID: 503

Here, Order ID 101 has two different transaction IDs (501 and 503). So, our program identifies that this order has multiple transactions and displays the result.

The user can also view all the stored transactions and check a particular Order ID.

**What we used and why:**

1. **HashMap:** We used HashMap to connect each Order ID with its transaction details. It makes searching for an order easier.
2. **ArrayList:** We used ArrayList because one order can have more than one transaction ID.
3. **Scanner:** We used Scanner to take Order IDs and Transaction IDs as input from the user.
4. **Loops:** We used loops to display and check the stored transaction details.

**Why we created this module:**

In a canteen, the same order may sometimes have multiple payment records. This can create confusion while checking payments. So, we created this module to identify such cases easily and make transaction tracking simpler.

**Example result:**

If Order ID 101 has transactions 501 and 503, our program displays that multiple transactions exist for that order.
 */