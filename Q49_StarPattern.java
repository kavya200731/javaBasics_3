import java.util.Scanner;

public class Q49_StarPattern {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Number of rows: ");
            int rows = scanner.nextInt();
            if (rows <= 0) {
                System.out.println("The number of rows must be positive.");
                return;
            }
            for (int row = 1; row <= rows; row++) {
                if (row == rows) {
                    for (int column = 0; column < 2 * rows - 1; column++) {
                        System.out.print("*");
                    }
                } else {
                    for (int column = 0; column < row; column++) {
                        System.out.print("*");
                    }
                    for (int space = 0; space < 2 * (rows - row) - 1; space++) {
                        System.out.print(" ");
                    }
                    for (int column = 0; column < row; column++) {
                        System.out.print("*");
                    }
                }
                System.out.println();
            }
        }
    }
}
