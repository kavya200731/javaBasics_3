import java.util.Scanner;

public class Q06_LargestPrimeDigit {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter an integer: ");
        long number = scanner.nextLong();
        int largest = -1;
        do {
            int digit = (int) Math.abs(number % 10);
            if ((digit == 2 || digit == 3 || digit == 5 || digit == 7) && digit > largest) {
                largest = digit;
            }
            number /= 10;
        } while (number != 0);
        if (largest == -1) {
            System.out.println("No prime digit found.");
        } else {
            System.out.println("Largest prime digit: " + largest);
        }
    
        }}
}
