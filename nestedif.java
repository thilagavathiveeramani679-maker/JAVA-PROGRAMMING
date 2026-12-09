import java.util.Scanner;
public class nestedif {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your mark:");
        int mark = sc.nextInt();
        if(mark>=50){
            System.out.println("you pass.");
        
            if(mark>=60){
                System.out.println("You are eligibilbe for scholarship.");
            }
            else{
                System.out.println("You are not eligible for scholarship.");
            }
        }
        else{
            System.out.println("You fail.");
        }
        sc.close();
    }
}
