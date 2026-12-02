import java.util.Scanner;

public class Q04_FoodOrdering {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.println("1. Sandwich - 80  2. Burger - 120  3. Pizza - 250");
        System.out.print("Choose an item: ");
        int choice = scanner.nextInt();
        double price;
        String item;
        switch (choice) {
            case 1:
                item = "Sandwich";
                price = 80;
                break;
            case 2:
                item = "Burger";
                price = 120;
                break;
            case 3:
                item = "Pizza";
                price = 250;
                break;
            default:
                System.out.println("Invalid food choice.");
                return;
        }
        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        if (quantity <= 0) {
            System.out.println("Quantity must be positive.");
            return;
        }
        System.out.printf("%s bill: %.2f%n", item, price * quantity);
    
        }}
}
