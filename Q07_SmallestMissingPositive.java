import java.util.Scanner;

public class Q07_SmallestMissingPositive {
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

        // Put each value v in index v - 1 when that position exists.
        for (int i = 0; i < n; i++) {
            while (values[i] > 0 && values[i] <= n && values[values[i] - 1] != values[i]) {
                int correctIndex = values[i] - 1;
                int temporary = values[i];
                values[i] = values[correctIndex];
                values[correctIndex] = temporary;
            }
        }
        int missing = 1;
        while (missing <= n && values[missing - 1] == missing) missing++;
        System.out.println("Smallest missing positive integer: " + missing);
    
        }}
}
