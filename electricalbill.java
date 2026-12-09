import java.util.Scanner;
public class electricalbill{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of units consumed:");
        int units = sc.nextInt();
        double bill;
        if(units <= 100){
            bill = units * 1.5;
            System.out.println("Your electricity bill is: " + bill);
        }
        else if(units <= 200){
            bill = units * 2.5;
            System.out.println("Your electricity bill is: " + bill);
        }
        else if(units <= 300){
            bill = units * 4;
            System.out.println("Your electricity bill is: " + bill);
        }
        else{
            bill = units * 5;
            System.out.println("Your electricity bill is: " + bill);
        }
        sc.close();
    }
}
