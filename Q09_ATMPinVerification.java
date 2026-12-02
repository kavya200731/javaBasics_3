import java.util.Scanner;

public class Q09_ATMPinVerification {
    private static final int CORRECT_PIN = 1234;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Enter PIN (attempt " + attempt + " of 3): ");
            int enteredPin = scanner.nextInt();
            if (enteredPin == CORRECT_PIN) {
                System.out.println("PIN verified. Access granted.");
                return;
            }
            System.out.println("Incorrect PIN.");
        }
        System.out.println("Maximum attempts reached. Access denied.");
    
        }}
}
