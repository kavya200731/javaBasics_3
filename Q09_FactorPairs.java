import java.util.Scanner;

public class Q09_FactorPairs {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();
        if (number <= 0) {
            System.out.println("Number must be positive.");
            return;
        }
        System.out.println("Factor pairs of " + number + ":");
        for (int factor = 1; factor <= number / factor; factor++) {
            if (number % factor == 0) {
                System.out.println(factor + " x " + (number / factor));
            }
        }
    
        }}
}
