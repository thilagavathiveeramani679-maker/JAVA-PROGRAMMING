import java.util.Scanner;
public class twodimensionaluserinput {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter blocks:");
        int blocks = sc.nextInt();
           System.out.println("Enter rows:");
        int rows = sc.nextInt();
           System.out.println("Enter columns:");
        int columns = sc.nextInt();
        int[][][] arr = new int[blocks][rows][columns];
        System.out.println("Enter array elements:");
        for(int i = 0;i < blocks; i++){
            for(int j = 0;j < rows ;j++){
                for(int k = 0; k < columns; k++){
                    arr[i][j][k] = sc.nextInt();
                }
            }
        }
        System.out.println("Multi dimensional array:");
        for(int i = 0;i < blocks; i++){
            for(int j =0;j < rows;j++){
                for(int k=0;k< columns;k++){
                    System.out.print(arr[i][j][k] +" ");
                }
                System.out.println();
            }
        }
        sc.close();
    }
}
