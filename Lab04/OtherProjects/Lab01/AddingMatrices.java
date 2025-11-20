import java.util.Scanner;

public class AddingMatrices {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of rows of the matrices: ");
        int n = scanner.nextInt();
        System.out.print("Enter the number of columns of the matrices: ");
        int m = scanner.nextInt();

        System.out.println("Enter the elements of the first matrix (A): ");
        double[][] a = new double[n][m];
        for (int i=0; i<n; i++){
            for (int j=0; j<m; j++){
                System.out.print("Enter the the value of A[" + (i+1) + "][" + (j+1) + "]: ");
                a[i][j] = scanner.nextDouble();
            }
        }

        System.out.println("Enter the elements of the second matrix (B): ");
        double[][] b = new double[n][m];
        for (int i=0; i<n; i++){
            for (int j=0; j<m; j++){
                System.out.print("Enter the the value of B[" + (i+1) + "][" + (j+1) + "]: ");
                b[i][j] = scanner.nextDouble();
            }
        }
        
        System.out.println("The resultant matrix (A+B) is: ");
        double[][] sum = new double[n][m];
        for (int i=0; i<n; i++){
            for (int j=0; j<m; j++){
                sum[i][j] = a[i][j] + b[i][j];
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }

        scanner.close();
    }   
}
