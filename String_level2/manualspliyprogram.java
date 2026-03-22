mport java.util.Scanner;

public class ManualSplitProgram {

   
    public static String[] manualSplit(String text) {

        int wordCount = 1;

        
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ')
                wordCount++;
        }

        String[] words = new String[wordCount];

        int index = 0;
        String temp = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch != ' ')
                temp += ch;
            else {
                words[index++] = temp;
                temp = "";
            }
        }

        words[index] = temp;

        return words;
    }

    
    public static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length)
            return false;

        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i]))
                return false;
        }
        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String text = sc.nextLine();

        String[] manual = manualSplit(text);
        String[] builtIn = text.split(" ");

        boolean result = compareArrays(manual, builtIn);

        System.out.println("Both same? " + result);

       
	}
}	
		