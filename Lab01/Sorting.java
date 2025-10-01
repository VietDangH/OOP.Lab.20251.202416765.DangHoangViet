import java.util.Scanner;
import java.util.Arrays;

public class Sorting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements of the array: ");
        int n = scanner.nextInt();
        double sum = 0;
        double[] arr = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = scanner.nextDouble();
            sum += arr[i];
        }

        double average = sum / n;

        Arrays.sort(arr);

        System.out.println("The sorted array: " + Arrays.toString(arr));
        System.out.println("The sum of the array: " + sum);
        System.out.println("The average value of the array: " + average);
        
        scanner.close();
    }
}
