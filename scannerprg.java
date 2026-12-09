import java.util.Scanner;
public class scannerprg {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter patient name:");
        String name = sc.nextLine();
        System.out.println("Enter disease name:");
        String disease =sc.nextLine();
        System.out.println("Enter patient age:");
        int age = sc.nextInt();
        System.out.println("Enter patient weight:");
        double weight = sc.nextDouble();
        System.out.println("Enter patient height:");
        double height = sc.nextDouble();
        System.out.println("Patient details are:");
        System.out.println(name);
        System.out.println(disease);
        System.out.println(age);
        System.out.println(weight);
        System.out.println(height);
        sc.close();
    }
}
    
