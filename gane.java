import java.util.Random;
import java.util.Scanner;
public class gane {
    static void playGame(int user, int computer) {
        if (user == computer) {
            System.out.println("Match Draw!");
        }
        else if ((user == 1 && computer == 3) ||
                 (user == 2 && computer == 1) ||
                 (user == 3 && computer == 2)) {
            System.out.println("User Wins!");
        }
        else {
            System.out.println("Computer Wins!");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();
        System.out.println("1. Rock");
        System.out.println("2. Paper");
        System.out.println("3. Scissors");
        System.out.print("Enter your choice: ");
        int user = sc.nextInt();
        int computer = r.nextInt(3) + 1;
        System.out.println("Computer choice: " + computer);
        if (user >= 1 && user <= 3) {
            playGame(user, computer);
        }
        else {
            System.out.println("Invalid Choice!");
        }
        sc.close();
    }
}

