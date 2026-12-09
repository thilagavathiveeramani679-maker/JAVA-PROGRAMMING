import java.util.Scanner;
public class threenumberlargest {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        int num1 = sc.nextInt();
        System.out.println("Enter second number:");
        int num2 = sc.nextInt();
        System.out.println("Enter third number:");  
        int num3 = sc.nextInt();
        if(num1>num2 && num1>num3){
            System.out.println("First number is the largest.");
        }
        else if(num2>num1 && num2>num3){
            System.out.println("Second number is the largest.");
        }
        else{
            System.out.println("Third number is the largest.");
        }
        sc.close();
    }
    
}
