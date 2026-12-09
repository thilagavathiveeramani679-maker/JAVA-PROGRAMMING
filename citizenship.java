import java.util.Scanner;
public class citizenship{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        System.out.println("Enter your nationality:");
        String nationality = sc.next();
        if (age >= 18){
            System.out.println("Your age is above 18");
            if (nationality.equals("Indian") && age >=18){
                System.out.println("You are eligible for Indian citizenship and you are eligible to vote.");
            } else {
                System.out.println("You are not eligible for Indian citizenship and you are not eligible to vote.");
            }
        } 
        else {
            System.out.println("Your age is below 18");
        }
        sc.close();
    }
}