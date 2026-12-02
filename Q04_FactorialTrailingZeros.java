import java.util.Scanner;

public class Q04_FactorialTrailingZeros {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter a non-negative integer: ");
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("N cannot be negative.");
            return;
        }
        // Every factor of 5 contributes one trailing zero; higher powers contribute additional zeros.
        long zeros = 0;
        for (long powerOfFive = 5; powerOfFive <= n; powerOfFive *= 5) {
            zeros += n / powerOfFive;
        }
        System.out.println("Trailing zeros in " + n + "!: " + zeros);
    
        }}
}
