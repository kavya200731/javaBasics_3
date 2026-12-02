import java.util.Scanner;

public class Q50_BinaryPattern {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Number of rows: ");
            int rows = scanner.nextInt();
            if (rows <= 0) {
                System.out.println("The number of rows must be positive.");
                return;
            }
            for (int row = 1; row <= rows; row++) {
                for (int column = 0; column < row; column++) {
                    System.out.print(column % 2 == 0 ? "1" : "0");
                }
                System.out.println();
            }
        }
    }
}
