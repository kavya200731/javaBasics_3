import java.util.Scanner;

public class Q03_DisariumNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter a non-negative integer: ");
        int number = scanner.nextInt();
        if (number < 0) {
            System.out.println("Number cannot be negative.");
            return;
        }
        int digitCount = 0;
        int copy = number;
        do {
            digitCount++;
            copy /= 10;
        } while (copy > 0);

        long sum = 0;
        copy = number;
        for (int position = digitCount; position >= 1; position--) {
            int digit = copy % 10;
            sum += integerPower(digit, position);
            copy /= 10;
        }
        System.out.println(sum == number ? "Disarium number." : "Not a Disarium number.");
    
        }}

    private static long integerPower(int base, int exponent) {
        long result = 1;
        for (int i = 0; i < exponent; i++) result *= base;
        return result;
    }
}
