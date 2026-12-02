import java.util.Scanner;

public class Q02_DivisibleBy3Or7 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();
        boolean by3 = number % 3 == 0;
        boolean by7 = number % 7 == 0;
        if (by3 && by7) {
            System.out.println("Divisible by both 3 and 7.");
        } else if (by3) {
            System.out.println("Divisible by 3 only.");
        } else if (by7) {
            System.out.println("Divisible by 7 only.");
        } else {
            System.out.println("Not divisible by 3 or 7.");
        }
    
        }}
}
