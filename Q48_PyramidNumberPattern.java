import java.util.Scanner;

public class Q48_PyramidNumberPattern {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Number of rows: ");
            int rows = scanner.nextInt();
            if (rows <= 0) {
                System.out.println("The number of rows must be positive.");
                return;
            }
            for (int row = 1; row <= rows; row++) {
                for (int space = 0; space < rows - row; space++) {
                    System.out.print(" ");
                }
                for (int value = row; value <= 2 * row - 1; value++) {
                    System.out.print(value);
                }
                for (int value = 2 * row - 2; value >= row; value--) {
                    System.out.print(value);
                }
                System.out.println();
            }
        }
    }
}
