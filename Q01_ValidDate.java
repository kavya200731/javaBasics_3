import java.util.Scanner;

public class Q01_ValidDate {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter day, month, and year: ");
        int day = scanner.nextInt();
        int month = scanner.nextInt();
        int year = scanner.nextInt();
        boolean valid = year >= 1 && month >= 1 && month <= 12 && day >= 1;
        if (valid) {
            int[] daysInMonth = {31, isLeapYear(year) ? 29 : 28, 31, 30, 31, 30,
                    31, 31, 30, 31, 30, 31};
            valid = day <= daysInMonth[month - 1];
        }
        System.out.println(valid ? "Valid date." : "Invalid date.");
    
        }}

    private static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }
}
