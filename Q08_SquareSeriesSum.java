import java.util.Scanner;

public class Q08_SquareSeriesSum {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Number of terms: ");
        int n = scanner.nextInt();
        if (n < 0) {
            System.out.println("Term count cannot be negative.");
            return;
        }
        long sum = 0;
        for (long value = 1; value <= n; value++) {
            sum += value * value;
        }
        System.out.println("Sum of the first " + n + " square terms: " + sum);
    
        }}
}
