import java.util.Scanner;

public class Q06_TwoDigitCombinations {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter three distinct digits from 1 to 9: ");
            int[] digits = new int[3];
            for (int index = 0; index < digits.length; index++) {
                digits[index] = scanner.nextInt();
                if (digits[index] < 1 || digits[index] > 9) {
                    System.out.println("Each digit must be from 1 to 9.");
                    return;
                }
                for (int previous = 0; previous < index; previous++) {
                    if (digits[index] == digits[previous]) {
                        System.out.println("The digits must be distinct.");
                        return;
                    }
                }
            }
            for (int first : digits) {
                for (int second : digits) {
                    if (first != second) {
                        System.out.println(first * 10 + second);
                    }
                }
            }
        }
    }
}
