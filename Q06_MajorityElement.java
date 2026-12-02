import java.util.Scanner;

public class Q06_MajorityElement {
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

        int candidate = 0;
        int votes = 0;
        for (int value : values) {
            if (votes == 0) candidate = value;
            votes += value == candidate ? 1 : -1;
        }
        int count = 0;
        for (int value : values) if (value == candidate) count++;
        if (count > n / 2) {
            System.out.println("Majority element: " + candidate);
        } else {
            System.out.println("No majority element.");
        }
    
        }}
}
