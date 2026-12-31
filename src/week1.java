public class week1 {

    public static void run() {

        int[] orders = {120, 250, 80, 300, 150, 450, 200};

        System.out.println("Canteen Orders:");

        for (int i = 0; i < orders.length; i++) {
            System.out.print(orders[i] + " ");
        }


        int totalRevenue = 0;

        for (int i = 0; i < orders.length; i++) {
            totalRevenue += orders[i];
        }

        System.out.println("\n\nTotal Revenue: Rs." + totalRevenue);


        int highestOrder = orders[0];

        for (int i = 1; i < orders.length; i++) {

            if (orders[i] > highestOrder) {
                highestOrder = orders[i];
            }
        }

        System.out.println("Highest Order: Rs." + highestOrder);

    
        int count = 0;

        for (int i = 0; i < orders.length; i++) {

            if (orders[i] > 200) {
                count++;
            }
        }

        System.out.println("Orders above Rs.200: " + count);

        System.out.println("\nComplexity Analysis:");
        System.out.println("Total Revenue: O(n)");
        System.out.println("Highest Order: O(n)");
        System.out.println("Count Orders: O(n)");
        System.out.println("Extra Space: O(1)");
    }
}