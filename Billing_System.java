package nawaz_projects;
 
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class  Billing_System{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("-------------------------WELCOME--------------------------");

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.println("\n------------------- ITEM LIST -------------------");
        System.out.println("T-shirts        Rs 350");
        System.out.println("Polo shirts     Rs 400");
        System.out.println("Casual shirts   Rs 450");
        System.out.println("Sweaters        Rs 580");
        System.out.println("Hoodies         Rs 550");
        System.out.println("Sweatshirts     Rs 500");
        System.out.println("Suits           Rs 680");
        System.out.println("Blazers         Rs 780");
        System.out.println("Jeans           Rs 800");
        System.out.println("Trousers        Rs 800");
        System.out.println("Cargo pants     Rs 850");
        System.out.println("Shorts          Rs 450");

        HashMap<String, Integer> items = new HashMap<>();

        items.put("T-shirts", 350);
        items.put("Polo shirts", 400);
        items.put("Casual shirts", 450);
        items.put("Sweaters", 580);
        items.put("Hoodies", 550);
        items.put("Sweatshirts", 500);
        items.put("Suits", 680);
        items.put("Blazers", 780);
        items.put("Jeans", 800);
        items.put("Trousers", 800);
        items.put("Cargo pants", 850);
        items.put("Shorts", 450);

        ArrayList<String> itemList = new ArrayList<>();
        ArrayList<Integer> quantityList = new ArrayList<>();
        ArrayList<Integer> priceList = new ArrayList<>();

        int totalPrice = 0;

        while (true) {

            System.out.print("\nPress 1 to Buy or 2 to Exit: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 2) {
                break;
            }

            if (choice == 1) {

                System.out.print("Enter Item Name: ");
                String item = sc.nextLine();

                if (items.containsKey(item)) {

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();

                    int price = items.get(item) * quantity;

                    itemList.add(item);
                    quantityList.add(quantity);
                    priceList.add(price);

                    totalPrice += price;

                } else {
                    System.out.println("Sorry, Item Not Available");
                }

            } else {
                System.out.println("Invalid Choice");
            }
        }

        if (totalPrice > 0) {

            double gst = (totalPrice * 5) / 100.0;
            double finalAmount = totalPrice + gst;

            DateTimeFormatter dtf =
                    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            LocalDateTime now = LocalDateTime.now();

            System.out.println("\n==============================================================");
            System.out.println("                     SYED MEN WEAR");
            System.out.println("                        PALAMANER");
            System.out.println("==============================================================");

            System.out.println("Customer Name : " + name);
            System.out.println("Date          : " + dtf.format(now));

            System.out.println("--------------------------------------------------------------");

            System.out.printf("%-5s %-20s %-10s %-10s\n",
                    "S.No", "Item", "Quantity", "Price");

            System.out.println("--------------------------------------------------------------");

            for (int i = 0; i < itemList.size(); i++) {

                System.out.printf("%-5d %-20s %-10d %-10d\n",
                        (i + 1),
                        itemList.get(i),
                        quantityList.get(i),
                        priceList.get(i));
            }

            System.out.println("--------------------------------------------------------------");

            System.out.printf("%40s %10d\n", "Total Amount : Rs", totalPrice);
            System.out.printf("%40s %10.2f\n", "GST (5%) : Rs", gst);

            System.out.println("--------------------------------------------------------------");

            System.out.printf("%40s %10.2f\n", "Final Amount : Rs", finalAmount);

            System.out.println("--------------------------------------------------------------");
            System.out.println("                    THANKS FOR VISITING");
            System.out.println("--------------------------------------------------------------");

        } else {
            System.out.println("No Items Purchased. Billing Cancelled.");
        }

        sc.close();
    }
}


