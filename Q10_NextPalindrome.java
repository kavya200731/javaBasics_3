import java.util.Scanner;

public class Q10_NextPalindrome {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a non-negative integer: ");
            long number = scanner.nextLong();
            if (number < 0) {
                System.out.println("Number cannot be negative.");
                return;
            }
            String original = Long.toString(number);
            char[] digits = original.toCharArray();

            for (int left = 0, right = digits.length - 1; left < right; left++, right--) {
                digits[right] = digits[left];
            }

            String palindrome = new String(digits);
            if (palindrome.compareTo(original) <= 0) {
                int left = (digits.length - 1) / 2;
                while (left >= 0 && digits[left] == '9') {
                    digits[left] = '0';
                    left--;
                }
                if (left < 0) {
                    if (digits.length == 19) {
                        System.out.println("No larger palindrome is available for this input.");
                        return;
                    }
                    StringBuilder nextLength = new StringBuilder(digits.length + 1);
                    nextLength.append('1');
                    for (int i = 0; i < digits.length - 1; i++) {
                        nextLength.append('0');
                    }
                    nextLength.append('1');
                    palindrome = nextLength.toString();
                } else {
                    digits[left]++;
                    for (int index = 0; index < digits.length / 2; index++) {
                        digits[digits.length - 1 - index] = digits[index];
                    }
                    palindrome = new String(digits);
                }
            }

            String maximumLong = Long.toString(Long.MAX_VALUE);
            if (palindrome.length() > maximumLong.length()
                    || (palindrome.length() == maximumLong.length()
                    && palindrome.compareTo(maximumLong) > 0)) {
                System.out.println("No larger palindrome is available for this input.");
                return;
            }
            System.out.println("Next palindrome: " + palindrome);
        }
    }
}
