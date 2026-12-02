import java.util.Scanner;

public class Q47_AlphabetPattern {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Maximum row width (1-26): ");
            int rows = scanner.nextInt();
            if (rows < 1 || rows > 26) {
                System.out.println("The row width must be between 1 and 26.");
                return;
            }
            for (int row = 1; row <= rows; row++) {
                printRow(row);
            }
            for (int row = rows - 1; row >= 1; row--) {
                printRow(row);
            }
        }
    }

    private static void printRow(int length) {
        for (int column = 0; column < length; column++) {
            System.out.print((char) ('A' + column));
        }
        System.out.println();
    }
}
