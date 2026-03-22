import java.util.Scanner;

public class Q8_VotingEligibility {

    public static int[] getAges(int n, Scanner sc) {
        int[] ages = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter age of student " + (i+1) + ": ");
            ages[i] = sc.nextInt();
        }

        return ages;
    }

    
    public static String[][] checkVote(int[] ages) {

        String[][] result = new String[ages.length][2];

        for (int i = 0; i < ages.length; i++) {
            result[i][0] = String.valueOf(ages[i]);

            if (ages[i] >= 18)
                result[i][1] = "Can Vote";
            else
                result[i][1] = "Cannot Vote";
        }

        return result;
    }

    
    public static void display(String[][] data) {

        System.out.println("\nAge   Status");

        for (int i = 0; i < data.length; i++)
            System.out.println(data[i][0] + "   " + data[i][1]);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] ages = getAges(10, sc);

        String[][] result = checkVote(ages);

        display(result);

       
    }
}