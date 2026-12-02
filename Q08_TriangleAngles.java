import java.util.Scanner;

public class Q08_TriangleAngles {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter the three angles in degrees: ");
        int first = scanner.nextInt();
        int second = scanner.nextInt();
        int third = scanner.nextInt();
        if (first <= 0 || second <= 0 || third <= 0 || first + second + third != 180) {
            System.out.println("These angles cannot form a triangle.");
        } else if (first == 90 || second == 90 || third == 90) {
            System.out.println("Valid right-angled triangle.");
        } else if (first > 90 || second > 90 || third > 90) {
            System.out.println("Valid obtuse-angled triangle.");
        } else {
            System.out.println("Valid acute-angled triangle.");
        }
    
        }}
}
