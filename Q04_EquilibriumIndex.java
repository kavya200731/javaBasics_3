import java.util.Scanner;

public class Q04_EquilibriumIndex {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Array size: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive.");
            return;
        }
        int[] values = new int[n];
        long total = 0;
        System.out.print("Enter " + n + " integers: ");
        for (int i = 0; i < n; i++) {
            values[i] = scanner.nextInt();
            total += values[i];
        }
        long leftSum = 0;
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (leftSum == total - leftSum - values[i]) {
                System.out.println("Equilibrium index (0-based): " + i);
                found = true;
            }
            leftSum += values[i];
        }
        if (!found) System.out.println("No equilibrium index.");
    
        }}
}
