import java.util.Scanner;

public class SubstringProgram {

    
    public static String createSubstring(String str, int start, int end) {
        String result = "";

        for (int i = start; i < end; i++) {
            result += str.charAt(i);
        }
        return result;
    }

    
    public static boolean compareStrings(String a, String b) {
        if (a.length() != b.length())
            return false;

        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string: ");
        String str = sc.next();

        System.out.print("Enter start index: ");
        int start = sc.nextInt();

        System.out.print("Enter end index: ");
        int end = sc.nextInt();

        String manual = createSubstring(str, start, end);
        String builtIn = str.substring(start, end);

        boolean result = compareStrings(manual, builtIn);

        System.out.println("Manual substring: " + manual);
        System.out.println("Built-in substring: " + builtIn);
        System.out.println("Both same? " + result);

        
    }
}