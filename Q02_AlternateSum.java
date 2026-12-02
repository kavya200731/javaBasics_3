import java.util.Scanner;

public class Q02_AlternateSum {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter N: ");
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("N cannot be negative.");
            return;
        }
        long sum = 0;
        for (int number = 1; number <= n; number += 2) {
            sum += number;
        }
        System.out.println("Sum of alternate positions (1, 3, 5, ...): " + sum);
    
        }}
}
