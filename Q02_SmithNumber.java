import java.util.Scanner;

public class Q02_SmithNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();
        if (number <= 1) {
            System.out.println("A Smith number must be a composite positive integer.");
            return;
        }
        int remaining = number;
        int factorDigitSum = 0;
        for (int factor = 2; factor <= remaining / factor; factor++) {
            while (remaining % factor == 0) {
                factorDigitSum += digitSum(factor);
                remaining /= factor;
            }
        }
        if (remaining > 1) factorDigitSum += digitSum(remaining);
        boolean composite = !isPrime(number);
        System.out.println(composite && digitSum(number) == factorDigitSum
                ? "Smith number." : "Not a Smith number.");
    
        }}

    private static int digitSum(int number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    private static boolean isPrime(int number) {
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) return false;
        }
        return true;
    }
}
