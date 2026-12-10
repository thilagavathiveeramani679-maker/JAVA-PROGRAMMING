import java.util.Scanner;
public class onlineshoppingdowhile{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int total = 0;
        int choice;
        do{
            System.out.println("Enter the price of the item: ");
            int price = sc.nextInt();
            total += price;
            System.out.println("Do you want to add another item? (1 for Yes, 0 for No): ");
            choice = sc.nextInt();
        }while (choice == 1);
        System.out.println("Total cost: " + total);
        sc.close();
    }
}
