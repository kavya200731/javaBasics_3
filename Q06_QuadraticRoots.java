
import java.util.Scanner;

public class Q06_QuadraticRoots {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Enter coefficients a, b, and c: ");
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double c = scanner.nextDouble();
        if (a == 0) {
            System.out.println("Coefficient a must not be zero.");
            return;
        }
        double discriminant = b * b - 4 * a * c;
        if (discriminant > 0) {
            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);
            System.out.printf("Two distinct real roots: %.4f and %.4f%n", root1, root2);
        } else if (discriminant == 0) {
            System.out.printf("One repeated real root: %.4f%n", -b / (2 * a));
        } else {
            System.out.println("Two complex roots.");
        }
    
        }}
}
