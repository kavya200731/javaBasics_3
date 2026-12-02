import java.util.Scanner;

public class Q07_SumOfPrimeFactors {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter an integer greater than 1: ");
        int number = scanner.nextInt();
        if (number <= 1) {
            System.out.println("Number must be greater than 1.");
            return;
        }
        int remaining = number;
        long sum = 0;
        for (int factor = 2; factor <= remaining / factor; factor++) {
            while (remaining % factor == 0) {
                sum += factor;
                remaining /= factor;
            }
        }
        if (remaining > 1) sum += remaining;
        System.out.println("Sum of prime factors (including repeats): " + sum);
    
        }}
}
