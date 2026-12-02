import java.util.Scanner;

public class Q07_DigitalRoot {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter a non-negative integer: ");
        long number = scanner.nextLong();
        if (number < 0) {
            System.out.println("Number cannot be negative.");
            return;
        }
        while (number >= 10) {
            long digitSum = 0;
            while (number > 0) {
                digitSum += number % 10;
                number /= 10;
            }
            number = digitSum;
        }
        System.out.println("Digital root: " + number);
    
        }}
}
