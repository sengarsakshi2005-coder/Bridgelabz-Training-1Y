 import java.util.Scanner;

public class Q7_TrimSpaces {

    
    public static int[] trimIndexes(String str) {

        int start = 0, end = 0;

        for (int i = 0; ; i++) {
            try {
                if (str.charAt(i) != ' ') {
                    start = i;
                    break;
                }
            } catch (Exception e) { break; }
        }

        
        int len = str.length();
        for (int i = len - 1; i >= 0; i--) {
            if (str.charAt(i) != ' ') {
                end = i;
                break;
            }
        }

        return new int[]{start, end};
    }

    // manual substring
    public static String manualSubstring(String str, int start, int end) {
        String result = "";

        for (int i = start; i <= end; i++)
            result += str.charAt(i);

        return result;
    }

    
    public static boolean compare(String a, String b) {
        if (a.length() != b.length())
            return false;

        for (int i = 0; i < a.length(); i++)
            if (a.charAt(i) != b.charAt(i))
                return false;

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text with spaces: ");
        String text = sc.nextLine();

        int[] pos = trimIndexes(text);

        String manual = manualSubstring(text, pos[0], pos[1]);
        String builtIn = text.trim();

        System.out.println("Manual Trim : " + manual);
        System.out.println("Built-in Trim: " + builtIn);
        System.out.println("Both same? " + compare(manual, builtIn));

        
    }
}