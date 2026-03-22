 import java.util.Scanner;

public class UpperCaseProgram {

    
    public static String manualUpper(String str) {
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            
            if (ch >= 'a' && ch <= 'z') {
                ch = (char)(ch - 32);   
            }

            result += ch;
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

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String manual = manualUpper(text);
        String builtIn = text.toUpperCase();

        boolean result = compareStrings(manual, builtIn);

        System.out.println("Manual Uppercase : " + manual);
        System.out.println("Built-in Uppercase : " + builtIn);
        System.out.println("Both same? " + result);

        
    }
}