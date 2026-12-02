import java.util.Scanner;

public class Q03_ExactlyThreeFactors {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter N: ");
        int n = scanner.nextInt();
        if (n < 1) {
            System.out.println("N must be positive.");
            return;
        }
        System.out.println("Numbers from 1 to " + n + " with exactly three factors:");
        for (int number = 2; number <= n; number++) {
            int root = (int) Math.sqrt(number);
            if (root * root == number && isPrime(root)) {
                System.out.print(number + " ");
            }
        }
        System.out.println();
    
        }}

    private static boolean isPrime(int number) {
        if (number < 2) return false;
        for (int divisor = 2; divisor * divisor <= number; divisor++) {
            if (number % divisor == 0) return false;
        }
        return true;
    }
}
