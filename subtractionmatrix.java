import java.util.Scanner;
public class subtractionmatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows for matrix a and b:");
        int rows = sc.nextInt();
        System.out.println("Enter columns for matrix a and b:");
        int columns = sc.nextInt();
        int[][] a = new int[rows][columns];
        int[][] b = new int[rows][columns];
        int[][] sub = new int[rows][columns];
        System.out.println("Enter array 1 elements (a):");
        for(int i =0;i<rows;i++){
            for(int j=0;j<columns;j++){
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter array 2 elements (b):");
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                b[i][j]=sc.nextInt();
            }
        }
        System.out.println("Subtraction of two matrix (sub):");
        for(int i=0;i<rows;i++){
            for(int j = 0;j < columns; j++){
                sub[i][j] = a[i][j] - b[i][j];
                System.out.print(sub[i][j] +" ");
            }
            System.out.println();
        }
        sc.close();
    }  
}

