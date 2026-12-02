
import java.util.Scanner;

public class Q05_MobileRecharge {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Selected recharge plan price: ");
        double planPrice = scanner.nextDouble();
        System.out.print("Applicable tax rate (%): ");
        double taxRate = scanner.nextDouble();
        if (planPrice < 0 || taxRate < 0) {
            System.out.println("Plan price and tax rate must be non-negative.");
            return;
        }
        double tax = planPrice * taxRate / 100;
        System.out.printf("Tax: %.2f%nFinal recharge amount: %.2f%n", tax, planPrice + tax);
    
        }}
}
