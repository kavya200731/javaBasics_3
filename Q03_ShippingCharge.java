import java.util.Scanner;

public class Q03_ShippingCharge {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Parcel weight in kg: ");
        double weight = scanner.nextDouble();
        if (weight <= 0) {
            System.out.println("Weight must be positive.");
        } else if (weight <= 1) {
            System.out.println("Shipping charge: 50");
        } else if (weight <= 5) {
            System.out.println("Shipping charge: 100");
        } else if (weight <= 10) {
            System.out.println("Shipping charge: 200");
        } else {
            System.out.println("Shipping charge: 300");
        }
    
        }}
}
