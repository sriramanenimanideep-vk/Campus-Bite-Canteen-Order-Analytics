
import java.util.*;

public class RecursiveOrderProcessor {

    public static int calculateTotal(int arr[], int n) {

        if (n == 0) {
            return 0;
        }

        return arr[n - 1] + calculateTotal(arr, n - 1);
    }

    public static int searchOrder(int arr[], int index, int target) {

        if (index == arr.length) {
            return -1;
        }

        if (arr[index] == target) {
            return index;
        }

        return searchOrder(arr, index + 1, target);
    }

    public static void run(Scanner sc) {

        System.out.println("\n--- RECURSIVE ORDER PROCESSOR ---");

        System.out.print("Enter number of orders: ");
        int n = sc.nextInt();

        int amounts[] = new int[n];

        System.out.println("Enter order amounts:");

        for (int i = 0; i < n; i++) {
            amounts[i] = sc.nextInt();
        }

        System.out.println("Total Order Amount: "
                + calculateTotal(amounts, n));

        System.out.print("Enter number of order IDs: ");
        int size = sc.nextInt();

        int ids[] = new int[size];

        System.out.println("Enter order IDs:");

        for (int i = 0; i < size; i++) {
            ids[i] = sc.nextInt();
        }

        System.out.print("Enter order ID to search: ");
        int target = sc.nextInt();

        int result = searchOrder(ids, 0, target);

        if (result == -1) {
            System.out.println("Order not found.");
        } else {
            System.out.println("Order found at index: " + result);
        }
    }
}
/*
### Module 2: Recursive Order Processor

In this module, we created a system to perform two operations related to canteen orders using recursion.

First, the user enters the number of orders and their amounts. Our program stores these amounts in an array and calculates the total using recursion.

For example, if the order amounts are 100, 200 and 300, our program adds them and displays the total as 600.

Next, the user enters a list of Order IDs and the Order ID they want to search for. Our program searches for that ID using recursion and displays whether the order is found or not.

For example, if the Order IDs are 101, 102 and 103, and the user searches for 102, our program displays that the order is found.

**What we used and why:**

- **Recursion:** To call the same method again until the operation is completed.
- **Arrays:** To store order amounts and Order IDs.
- **Scanner:** To get input from the user.
- **Base Condition:** To stop the recursive method when the task is completed.

**Why we created this module:**

Our main aim was to understand recursion and apply it to simple canteen-related operations like calculating the total order amount and searching for an Order ID.
 */