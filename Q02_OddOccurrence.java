import java.util.Scanner;

public class Q02_OddOccurrence {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Array size: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive.");
            return;
        }
        int result = 0;
        System.out.print("Enter " + n + " integers: ");
        for (int i = 0; i < n; i++) result ^= scanner.nextInt();
        System.out.println("Element occurring an odd number of times: " + result);
    
        }}
}
