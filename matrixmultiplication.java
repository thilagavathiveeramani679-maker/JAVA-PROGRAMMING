import java.util.Scanner;
public class matrixmultiplication{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and columns of matrix A:");
        int rows1 = sc.nextInt();
        int cols1 = sc.nextInt();
        System.out.println("Enter rows and columns of matrix B:");
        int rows2 = sc.nextInt();
        int cols2 = sc.nextInt();
        if (cols1 != rows2) {
            System.out.println("Multiplication not possible");
            return;
        }
        int[][] arr1 = new int[rows1][cols1];
        int[][] arr2 = new int[rows2][cols2];
        int[][] result = new int[rows1][cols2];
        System.out.println("Enter matrix A elements:");
        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols1; j++) {
                arr1[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter matrix B elements:");
        for (int i = 0; i < rows2; i++) {
            for (int j = 0; j < cols2; j++) {
                arr2[i][j] = sc.nextInt();
            }
        }
        System.out.println("Multiplication of two matrices:");
        for (int i = 0; i < rows1; i++) {
            for (int j = 0; j < cols2; j++) {
                for (int k = 0; k < cols1; k++) {
                    result[i][j] += arr1[i][k] * arr2[k][j];
                }
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}