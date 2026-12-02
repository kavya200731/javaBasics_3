import java.util.Scanner;

public class Q10_MultipleOf4Or6 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        boolean divisibleBy4 = number % 4 == 0;
        boolean divisibleBy6 = number % 6 == 0;
        System.out.println(divisibleBy4 ^ divisibleBy6
                ? "Multiple of exactly one of 4 and 6."
                : "Not a multiple of exactly one of 4 and 6.");
    
        }}
}
