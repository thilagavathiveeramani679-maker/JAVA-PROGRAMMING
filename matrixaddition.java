import java.util.Scanner;
public class matrixaddition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows for matrix a and b:");
        int rows = sc.nextInt();
        System.out.println("Enter columns for matrix a and b:");
        int columns = sc.nextInt();
        int[][] arr1= new int[rows][columns];
        int[][] arr2 = new int[rows][columns];
        int[][] sum = new int[rows][columns];
        System.out.println("Enter array 1 elements (arr1):");
        for(int i =0;i<rows;i++){
            for(int j=0;j<columns;j++){
                arr1[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter array 2 elements (arr2):");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                arr2[i][j]=sc.nextInt();
            }
        }
        System.out.println("Addition of two matrix (sum):");
        for(int i=0;i<rows;i++){
            for(int j = 0;j < columns; j++){
                sum[i][j] = arr1[i][j] + arr2[i][j];
                System.out.print(sum[i][j] +" ");
            }
            System.out.println();
        }
        sc.close();

    }  
}
