import java.util.Scanner;

public class Q04_KeithNumber {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();
        if (number < 10) {
            System.out.println("Not a Keith number.");
            return;
        }
        int digitCount = 0;
        for (int copy = number; copy > 0; copy /= 10) digitCount++;
        int[] digits = new int[digitCount];
        int copy = number;
        for (int index = digits.length - 1; index >= 0; index--) {
            digits[index] = copy % 10;
            copy /= 10;
        }
        boolean keith = false;
        while (true) {
            long nextTerm = 0;
            for (int digit : digits) nextTerm += digit;
            if (nextTerm == number) {
                keith = true;
                break;
            }
            if (nextTerm > number) break;
            for (int index = 0; index < digits.length - 1; index++) {
                digits[index] = digits[index + 1];
            }
            digits[digits.length - 1] = (int) nextTerm;
        }
        System.out.println(keith ? "Keith number." : "Not a Keith number.");
    
        }}
}
