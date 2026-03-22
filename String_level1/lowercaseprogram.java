 import java.util.Scanner;

public class LowerCaseProgram {

    
    public static String manualLower(String str) {
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char)(ch + 32);   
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

        String manual = manualLower(text);
        String builtIn = text.toLowerCase();

        boolean result = compareStrings(manual, builtIn);

        System.out.println("Manual Lowercase : " + manual);
        System.out.println("Built-in Lowercase : " + builtIn);
        System.out.println("Both same? " + result);

       
    }
}