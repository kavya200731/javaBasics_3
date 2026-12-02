import java.util.Scanner;

public class Q09_OvertimePayment {
    private static final double OVERTIME_RATE_PER_HOUR = 150.0;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Hours worked: ");
        double hours = scanner.nextDouble();
        if (hours < 0) {
            System.out.println("Hours cannot be negative.");
            return;
        }
        double overtimeHours = Math.max(0, hours - 40);
        System.out.printf("Overtime hours: %.2f%nOvertime payment (150 per hour): %.2f%n",
                overtimeHours, overtimeHours * OVERTIME_RATE_PER_HOUR);
    
        }}
}
