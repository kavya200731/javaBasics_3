import java.util.Scanner;

public class Q09_KadaneAlgorithm {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Array size: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive.");
            return;
        }
        System.out.print("Enter " + n + " integers: ");
        long bestSum = scanner.nextInt();
        long currentSum = bestSum;
        for (int i = 1; i < n; i++) {
            long value = scanner.nextInt();
            currentSum = Math.max(value, currentSum + value);
            bestSum = Math.max(bestSum, currentSum);
        }
        System.out.println("Maximum contiguous subarray sum: " + bestSum);
    
        }}
}
