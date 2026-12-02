import java.util.Scanner;

public class Q10_NumberToWords {
    private static final String[] WORDS = {
            "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"
    };

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter an integer: ");
        long number = scanner.nextLong();
        boolean negative = number < 0;
        if (number == 0) {
            System.out.println(WORDS[0]);
            return;
        }
        int[] digits = new int[19];
        int count = 0;
        // Keep the working value non-positive so Long.MIN_VALUE is safe to process.
        long remaining = number > 0 ? -number : number;
        while (remaining < 0) {
            digits[count++] = (int) -(remaining % 10);
            remaining /= 10;
        }
        if (negative) {
            System.out.print("minus ");
        }
        for (int index = count - 1; index >= 0; index--) {
            System.out.print(WORDS[digits[index]]);
            if (index > 0) System.out.print(" ");
        }
        System.out.println();
    
        }}
}
