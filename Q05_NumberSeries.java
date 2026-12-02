import java.util.Scanner;

public class Q05_NumberSeries {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Number of terms: ");
        int terms = scanner.nextInt();
        if (terms < 0) {
            System.out.println("Term count cannot be negative.");
            return;
        }
        for (long index = 1; index <= terms; index++) {
            System.out.print(index * (index + 1));
            if (index < terms) System.out.print(", ");
        }
        System.out.println();
    
        }}
}
