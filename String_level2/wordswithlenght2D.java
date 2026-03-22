

 import java.util.Scanner;

public class WordsWithLength2D {

    
    public static int findLength(String str) {
        int count = 0;

        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {}

        return count;
    }

   
    public static String[] manualSplit(String text) {
        int words = 1;

        for (int i = 0; i < text.length(); i++)
            if (text.charAt(i) == ' ')
                words++;

        String[] arr = new String[words];

        int idx = 0;
        String temp = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch != ' ')
                temp += ch;
            else {
                arr[idx++] = temp;
                temp = "";
            }
        }
        arr[idx] = temp;

        return arr;
    }

    
    public static String[][] create2D(String[] words) {
        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String text = sc.nextLine();

        String[] words = manualSplit(text);
        String[][] result = create2D(words);

        System.out.println("Word   Length");

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + " -> " + result[i][1]);
        }

        
    }
}