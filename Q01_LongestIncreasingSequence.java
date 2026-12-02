import java.util.Scanner;

public class Q01_LongestIncreasingSequence {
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
        int bestStart = 0;
        int bestLength = 1;
        int currentStart = 0;
        for (int i = 1; i < n; i++) {
            if (values[i] <= values[i - 1]) currentStart = i;
            int currentLength = i - currentStart + 1;
            if (currentLength > bestLength) {
                bestStart = currentStart;
                bestLength = currentLength;
            }
        }
        System.out.print("Longest consecutive increasing sequence: ");
        for (int i = bestStart; i < bestStart + bestLength; i++) {
            System.out.print(values[i] + (i + 1 == bestStart + bestLength ? "" : " "));
        }
        System.out.println();
    
        }}
}
