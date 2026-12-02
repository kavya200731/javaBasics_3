import java.util.Scanner;

public class Q05_LeadersInArray {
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
        boolean[] leader = new boolean[n];
        int greatestOnRight = Integer.MIN_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            if (i == n - 1 || values[i] > greatestOnRight) {
                leader[i] = true;
                greatestOnRight = values[i];
            }
        }
        System.out.print("Leaders: ");
        for (int i = 0; i < n; i++) {
            if (leader[i]) System.out.print(values[i] + " ");
        }
        System.out.println();
    
        }}
}
