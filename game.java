import java.util.Scanner;
import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");
        System.out.print("Enter your choice: ");
        int user = sc.nextInt();
        int computer = rand.nextInt(3) + 1;
        System.out.println("Your choice: " + user);
        System.out.println("Computer choice: " + computer);
        if (user == computer) {
            System.out.println("Match Draw!");
        }
        else if ((user == 1 && computer == 3) ||
                 (user == 2 && computer == 1) ||
                 (user == 3 && computer == 2)) {
            System.out.println("You Win!");
        }
        else if (user >= 1 && user <= 3) {
            System.out.println("Computer Wins!");
        }
        else {
            System.out.println("Invalid Choice!");
        }

        sc.close();
    }
}




	
Pause mobile notifications while you're using this device
To pause Chat mobile notifications while you’re active on this device, allow your browser to detect if you’re active or away. Click Continue and then Allow when prompted by your browser.
