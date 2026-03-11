import java.util.*;

public class MinDiscountItem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        int minDiscount = Integer.MAX_VALUE;
        ArrayList<String> items = new ArrayList<>();

        for(int i = 0; i < n; i++) {

            String input = sc.nextLine();
            String[] parts = input.split(",");

            String name = parts[0];
            int price = Integer.parseInt(parts[1]);
            int discountPercent = Integer.parseInt(parts[2]);

            // calculate discount amount
            int discountAmount = (price * discountPercent) / 100;

            if(discountAmount < minDiscount) {
                minDiscount = discountAmount;
                items.clear();
                items.add(name);
            }
            else if(discountAmount == minDiscount) {
                items.add(name);
            }
        }

        // print item(s) with minimum discount
        for(String item : items) {
            System.out.println(item);
        }

        sc.close();
    }
}