import java.util.Arrays;
import java.util.Scanner;

public class Q08_EvenOddIndexArrangement {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
        System.out.print("Array size: ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive.");
            return;
        }
        int[] values = new int[n];
        System.out.print("Enter " + n + " integers: ");
        for (int i = 0; i < n; i++) values[i] = scanner.nextInt();
        Arrays.sort(values);
        int evenIndexCount = (n + 1) / 2;
        if (evenIndexCount < n && values[evenIndexCount - 1] >= values[evenIndexCount]) {
            System.out.println("It is not possible to make every even-index value strictly smaller.");
            return;
        }
        int[] arranged = new int[n];
        int low = 0;
        int high = evenIndexCount;
        for (int index = 0; index < n; index++) {
            arranged[index] = index % 2 == 0 ? values[low++] : values[high++];
        }
        System.out.println("Rearranged array: " + Arrays.toString(arranged));
    
        }}
}
