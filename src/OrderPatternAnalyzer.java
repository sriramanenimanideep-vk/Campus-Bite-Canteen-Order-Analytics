
import java.util.*;

public class OrderPatternAnalyzer {

    public static void run(Scanner sc) {

        System.out.println("\n--- ORDER PATTERN ANALYZER ---");

        System.out.print("Enter number of sales records: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid number of records.");
            return;
        }

        int sales[] = new int[n];

        System.out.println("Enter sales amounts:");

        for (int i = 0; i < n; i++) {
            sales[i] = sc.nextInt();
        }

        // PREFIX SUM

        int prefix[] = new int[n];

        prefix[0] = sales[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + sales[i];
        }

        System.out.println("\nPrefix Sum Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(prefix[i] + " ");
        }

        System.out.print("\nEnter starting position: ");
        int left = sc.nextInt();

        System.out.print("Enter ending position: ");
        int right = sc.nextInt();

        if (left >= 1 && right <= n && left <= right) {

            int total;

            if (left == 1) {
                total = prefix[right - 1];
            } else {
                total = prefix[right - 1] - prefix[left - 2];
            }

            System.out.println("Total Revenue: " + total);

        } else {
            System.out.println("Invalid range.");
        }

        // SLIDING WINDOW

        System.out.print("\nEnter window size: ");
        int k = sc.nextInt();

        if (k > 0 && k <= n) {

            int sum = 0;

            for (int i = 0; i < k; i++) {
                sum += sales[i];
            }

            int max = sum;
            int start = 0;

            for (int i = k; i < n; i++) {

                sum = sum + sales[i] - sales[i - k];

                if (sum > max) {
                    max = sum;
                    start = i - k + 1;
                }
            }

            System.out.println("Highest sales: " + max);
            System.out.println("Starting position: " + (start + 1));
            System.out.println("Ending position: " + (start + k));

        } else {
            System.out.println("Invalid window size.");
        }

        // TWO POINTERS

        int sorted[] = Arrays.copyOf(sales, n);

        Arrays.sort(sorted);

        System.out.print("\nEnter target amount: ");
        int target = sc.nextInt();

        int i = 0;
        int j = n - 1;

        boolean found = false;

        while (i < j) {

            int sum = sorted[i] + sorted[j];

            if (sum == target) {

                System.out.println("Matching amounts: "
                        + sorted[i] + " and " + sorted[j]);

                found = true;
                break;

            } else if (sum < target) {
                i++;
            } else {
                j--;
            }
        }

        if (!found) {
            System.out.println("No matching pair found.");
        }
    }
}
/*
### Module 3: Order Pattern Analyzer

In this module, we created a system to analyse canteen sales using three DSA techniques.

First, we used **Prefix Sum** to calculate the total sales between two given positions.

For example, if the sales are 10, 20, 30 and 40, and we want the total from position 2 to 4, our program gives 90.

Next, we used **Sliding Window** to find the highest sales within a fixed number of consecutive records.

For example, if the sales are 10, 20, 30, 40 and 50, and the window size is 3, our program checks groups of three consecutive values and finds the highest total, which is 120.

Finally, we used **Two Pointers** to find two sales amounts whose sum matches a given target.

For example, if the numbers are 10, 20, 30 and 40, and the target is 50, our program finds 10 + 40 = 50.

**What we used and why:**

- **Prefix Sum:** To calculate the total sales between two positions quickly.
- **Sliding Window:** To find the highest sales in consecutive records.
- **Two Pointers:** To find two numbers that match a target sum.
- **Arrays:** To store the sales values.
- **Scanner:** To get input from the user.

**Why we created this module:**

Our main aim was to understand these three DSA techniques and apply them to canteen sales analysis.w
 */
