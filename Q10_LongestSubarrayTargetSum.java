import java.util.Scanner;

public class Q10_LongestSubarrayTargetSum {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Array size: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive.");
            return;
        }
        int[] values = new int[n];
        System.out.print("Enter " + n + " integers: ");
        for (int i = 0; i < n; i++) values[i] = scanner.nextInt();
        System.out.print("Target sum: ");
        long target = scanner.nextLong();
        int bestStart = -1;
        int bestLength = 0;
        for (int start = 0; start < n; start++) {
            long sum = 0;
            for (int end = start; end < n; end++) {
                sum += values[end];
                int length = end - start + 1;
                if (sum == target && length > bestLength) {
                    bestStart = start;
                    bestLength = length;
                }
            }
        }
        if (bestStart == -1) {
            System.out.println("No subarray has the target sum.");
        } else {
            System.out.print("Longest matching subarray (0-based indices " + bestStart + " to "
                    + (bestStart + bestLength - 1) + "): ");
            for (int i = bestStart; i < bestStart + bestLength; i++) {
                System.out.print(values[i] + (i + 1 == bestStart + bestLength ? "" : " "));
            }
            System.out.println();
        }
    
        }}
}
