import java.util.Scanner;

public class StringLengthWithoutLength {

   
    public static int findLength(String str) {
        int count = 0;

        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {
            
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.next();

        int manual = findLength(str);
        int builtIn = str.length();

        System.out.println("Manual length: " + manual);
        System.out.println("Built-in length: " + builtIn);

        
    }
}