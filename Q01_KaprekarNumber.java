import java.util.Scanner;

public class Q01_KaprekarNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter a non-negative integer: ");
        int number = scanner.nextInt();
        if (number <= 0) {
            System.out.println("Number must be positive.");
            return;
        }
        long square = (long) number * number;
        long placeValue = 10;
        int remaining = number;
        while (remaining >= 10) {
            placeValue *= 10;
            remaining /= 10;
        }
        long leftPart = square / placeValue;
        long rightPart = square % placeValue;
        boolean kaprekar = number == 1 || leftPart + rightPart == number;
        System.out.println(kaprekar ? "Kaprekar number." : "Not a Kaprekar number.");
    
        }}
}
