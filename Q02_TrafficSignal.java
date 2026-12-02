import java.util.Scanner;

public class Q02_TrafficSignal {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter signal color (RED, YELLOW, GREEN): ");
        String signal = scanner.next().toUpperCase();
        switch (signal) {
            case "RED":
                System.out.println("Stop.");
                break;
            case "YELLOW":
                System.out.println("Wait / prepare to stop.");
                break;
            case "GREEN":
                System.out.println("Go.");
                break;
            default:
                System.out.println("Invalid signal color.");
        }
    
        }}
}
