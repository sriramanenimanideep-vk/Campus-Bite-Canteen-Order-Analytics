public class Week3 {

    public static void run() {

        String[] foodItems = {
                "Burger",
                "Pizza",
                "Sandwich",
                "Biryani",
                "Dosa"
        };

        int[] prices = {80, 150, 60, 120, 50};

        System.out.println("CANTEEN MENU");

    
        for (int i = 0; i < foodItems.length; i++) {

            System.out.println(
                    foodItems[i] + " - Rs." + prices[i]
            );
        }

    
        int minIndex = 0;

        for (int i = 1; i < prices.length; i++) {

            if (prices[i] < prices[minIndex]) {
                minIndex = i;
            }
        }

        System.out.println("\nCheapest Item: " +
                foodItems[minIndex]);


        int maxIndex = 0;

        for (int i = 1; i < prices.length; i++) {

            if (prices[i] > prices[maxIndex]) {
                maxIndex = i;
            }
        }

        System.out.println("Most Expensive Item: " +
                foodItems[maxIndex]);

        String searchItem = "Biryani";

        boolean found = false;

        for (int i = 0; i < foodItems.length; i++) {

            if (foodItems[i].equalsIgnoreCase(searchItem)) {

                System.out.println("\nItem Found: " +
                        foodItems[i]);

                System.out.println("Price: Rs." + prices[i]);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nItem Not Available");
        }

        System.out.println("\nComplexity Analysis:");
        System.out.println("Display Menu: O(n)");
        System.out.println("Find Cheapest: O(n)");
        System.out.println("Find Expensive: O(n)");
        System.out.println("Search Item: O(n)");
    }
}