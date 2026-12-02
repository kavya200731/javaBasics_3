import java.util.Scanner;

public class Q03_StudentResult {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter marks in three subjects (0-100): ");
        double first = scanner.nextDouble();
        double second = scanner.nextDouble();
        double third = scanner.nextDouble();
        if (first < 0 || first > 100 || second < 0 || second > 100 || third < 0 || third > 100) {
            System.out.println("Each mark must be between 0 and 100.");
            return;
        }
        System.out.println("1. Total marks  2. Average  3. Grade");
        System.out.print("Select result: ");
        int choice = scanner.nextInt();
        double total = first + second + third;
        double average = total / 3;
        switch (choice) {
            case 1:
                System.out.printf("Total marks: %.2f / 300%n", total);
                break;
            case 2:
                System.out.printf("Average: %.2f%n", average);
                break;
            case 3:
                String grade = average >= 90 ? "A" : average >= 75 ? "B"
                        : average >= 60 ? "C" : average >= 40 ? "D" : "F";
                System.out.println("Grade: " + grade);
                break;
            default:
                System.out.println("Invalid result option.");
        }
    
        }}
}
