import java.util.Scanner;
public class armstrongnumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        int originalNum = num;
        int sum = 0;
        while(num!=0){
            int digit = num % 10;
            sum += digit*digit*digit;
            num=num/10;
        }
        if(sum == originalNum){
            System.out.println(originalNum + " is a Armstrong number.");
        }else{
            System.out.println(originalNum + " is not a Armstrong number.");
        }
        sc.close();
    }
}
