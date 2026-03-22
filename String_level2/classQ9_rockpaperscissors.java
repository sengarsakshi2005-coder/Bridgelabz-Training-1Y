mport java.util.Scanner;
import java.util.Random;

public class Q9_RockPaperScissors {

    public static int winner(String user, String comp) {

        if (user.equals(comp))
            return 0;

        if ((user.equals("rock") && comp.equals("scissors")) ||
            (user.equals("paper") && comp.equals("rock")) ||
            (user.equals("scissors") && comp.equals("paper")))
            return 1;

        return 2;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        String[] options = {"rock", "paper", "scissors"};

        int userWin = 0, compWin = 0, draw = 0;

        System.out.print("Enter number of rounds: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.print("Enter choice (rock/paper/scissors): ");
            String user = sc.next();

            String comp = options[r.nextInt(3)];

            System.out.println("Computer: " + comp);

            int res = winner(user, comp);

            if (res == 1) userWin++;
            else if (res == 2) compWin++;
            else draw++;
        }

        System.out.println("\nResults:");
        System.out.println("User Wins: " + userWin);
        System.out.println("Computer Wins: " + compWin);
        System.out.println("Draws: " + draw);

        double userPercent = (userWin * 100.0) / n;
        double compPercent = (compWin * 100.0) / n;

        System.out.println("User Win %: " + userPercent);
        System.out.println("Computer Win %: " + compPercent);

        
    }
}