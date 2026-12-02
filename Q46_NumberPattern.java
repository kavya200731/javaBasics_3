import java.util.Scanner;

public class Q46_NumberPattern {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Number of rows: ");
            int rows = scanner.nextInt();
            if (rows <= 0) {
                System.out.println("The number of rows must be positive.");
                return;
            }
            long value = 1;
            for (int row = 1; row <= rows; row++) {
                for (int column = 1; column <= row; column++) {
                    System.out.print(value++ + (column == row ? "" : " "));
                }
                System.out.println();
            }
        }
    }
}
