import java.util.Scanner;

public class Q05_PronicNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter a non-negative integer: ");
        int number = scanner.nextInt();
        if (number < 0) {
            System.out.println("Number cannot be negative.");
            return;
        }
        boolean pronic = false;
        for (long value = 0; value * (value + 1) <= number; value++) {
            if (value * (value + 1) == number) {
                pronic = true;
                break;
            }
        }
        System.out.println(pronic ? "Pronic number." : "Not a pronic number.");
    
        }}
}
