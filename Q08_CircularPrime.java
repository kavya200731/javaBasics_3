import java.util.Scanner;

public class Q08_CircularPrime {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();
        if (number < 1) {
            System.out.println("Number must be positive.");
            return;
        }
        int digits = 0;
        int copy = number;
        while (copy > 0) {
            digits++;
            copy /= 10;
        }
        long placeValue = 1;
        for (int i = 1; i < digits; i++) placeValue *= 10;
        long rotation = number;
        boolean circularPrime = true;
        for (int i = 0; i < digits; i++) {
            if (!isPrime(rotation)) {
                circularPrime = false;
                break;
            }
            rotation = (rotation % 10) * placeValue + rotation / 10;
        }
        System.out.println(circularPrime ? "Circular prime." : "Not a circular prime.");
    
        }}

    private static boolean isPrime(long number) {
        if (number < 2) return false;
        for (long divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) return false;
        }
        return true;
    }
}
