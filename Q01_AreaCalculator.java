import java.util.Scanner;

public class Q01_AreaCalculator {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.println("1. Square  2. Circle  3. Rectangle  4. Trapezium");
        System.out.print("Choose a shape: ");
        int choice = scanner.nextInt();
        double area;
        switch (choice) {
            case 1:
                System.out.print("Side: ");
                double side = scanner.nextDouble();
                if (side < 0) {
                    System.out.println("Dimensions cannot be negative.");
                    return;
                }
                area = side * side;
                break;
            case 2:
                System.out.print("Radius: ");
                double radius = scanner.nextDouble();
                if (radius < 0) {
                    System.out.println("Dimensions cannot be negative.");
                    return;
                }
                area = Math.PI * radius * radius;
                break;
            case 3:
                System.out.print("Length and width: ");
                double length = scanner.nextDouble();
                double width = scanner.nextDouble();
                if (length < 0 || width < 0) {
                    System.out.println("Dimensions cannot be negative.");
                    return;
                }
                area = length * width;
                break;
            case 4:
                System.out.print("Two parallel sides and height: ");
                double firstSide = scanner.nextDouble();
                double secondSide = scanner.nextDouble();
                double height = scanner.nextDouble();
                if (firstSide < 0 || secondSide < 0 || height < 0) {
                    System.out.println("Dimensions cannot be negative.");
                    return;
                }
                area = (firstSide + secondSide) * height / 2;
                break;
            default:
                System.out.println("Invalid shape choice.");
                return;
        }
        System.out.printf("Area: %.2f%n", area);
    
        }}
}
