import java.util.Scanner;

public class Q07_ValidTime {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter hour and minute in 24-hour format: ");
        int hour = scanner.nextInt();
        int minute = scanner.nextInt();
        boolean valid = hour >= 0 && hour <= 23 && minute >= 0 && minute <= 59;
        System.out.println(valid ? "Valid time." : "Invalid time.");
    
        }}
}
