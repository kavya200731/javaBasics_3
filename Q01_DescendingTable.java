import java.util.Scanner;

public class Q01_DescendingTable {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Number and highest multiplier: ");
        int number = scanner.nextInt();
        int limit = scanner.nextInt();
        if (limit < 1) {
            System.out.println("Multiplier limit must be positive.");
            return;
        }
        for (int multiplier = limit; multiplier >= 1; multiplier--) {
            System.out.println(number + " x " + multiplier + " = " + (number * multiplier));
        }
    
        }}
}
