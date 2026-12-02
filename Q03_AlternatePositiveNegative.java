import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Q03_AlternatePositiveNegative {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Array size: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive.");
            return;
        }
        List<Integer> positives = new ArrayList<>();
        List<Integer> negatives = new ArrayList<>();
        List<Integer> zeros = new ArrayList<>();
        System.out.print("Enter " + n + " integers: ");
        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
            if (value > 0) positives.add(value);
            else if (value < 0) negatives.add(value);
            else zeros.add(value);
        }
        List<Integer> arranged = new ArrayList<>();
        int positiveIndex = 0;
        int negativeIndex = 0;
        while (positiveIndex < positives.size() && negativeIndex < negatives.size()) {
            arranged.add(positives.get(positiveIndex++));
            arranged.add(negatives.get(negativeIndex++));
        }
        while (positiveIndex < positives.size()) arranged.add(positives.get(positiveIndex++));
        while (negativeIndex < negatives.size()) arranged.add(negatives.get(negativeIndex++));
        arranged.addAll(zeros);
        System.out.println("Alternating positive and negative order (extra values and zeros follow):");
        for (int value : arranged) System.out.print(value + " ");
        System.out.println();
    
        }}
}
