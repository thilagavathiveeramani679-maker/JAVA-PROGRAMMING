import java.util.Scanner;
public class ifelse {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your mark:");
        int mark = sc.nextInt();
        if(mark >= 50){
            System.out.println("Pass.");
        } else {
            System.out.println("Fail.");
        }
        sc.close();
    }
}
       
