public class Week2 {

    public static int totalRevenue(int[] orders, int n) {

        if (n == 0) {
            return 0;
        }

        return orders[n - 1] + totalRevenue(orders, n - 1);
    }

    public static int countOrders(int n) {

        if (n == 0) {
            return 0;
        }

        return 1 + countOrders(n - 1);
    }

    public static int highestOrder(int[] orders, int n) {

        if (n == 1) {
            return orders[0];
        }

        int previousHighest = highestOrder(orders, n - 1);

        return Math.max(orders[n - 1], previousHighest);
    }

    public static void run() {

        int[] orders = {120, 250, 80, 300, 150, 450, 200};

        int n = orders.length;

        System.out.println("Total Revenue: Rs." +
                totalRevenue(orders, n));

        System.out.println("Total Orders: " +
                countOrders(n));

        System.out.println("Highest Order: Rs." +
                highestOrder(orders, n));

        System.out.println("\nRecursion Analysis:");
        System.out.println("Total Revenue: O(n)");
        System.out.println("Count Orders: O(n)");
        System.out.println("Highest Order: O(n)");
        System.out.println("Stack Space: O(n)");
    }
}