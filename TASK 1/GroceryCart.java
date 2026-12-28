
import java.util.Scanner;
import java.util.ArrayList;

public class GroceryCart {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> prices = new ArrayList<>();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            prices.add(sc.nextInt());
        }

        int total = 0;

        int highest = prices.get(0);
        int lowest = prices.get(0);

        for (int price : prices) {

            total = total + price;

            if (price > highest) {
                highest = price;
            }

            if (price < lowest) {
                lowest = price;
            }
        }

        System.out.println("Product Prices: " + prices);
        System.out.println("Total Price: " + total);
        System.out.println("Highest Price: " + highest);
        System.out.println("Lowest Price: " + lowest);

        sc.close();
    }
}
