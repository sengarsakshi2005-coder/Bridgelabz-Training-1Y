import java.util.Scanner;

public class Q5_VowelConsonantCount {

   
    public static int checkChar(char ch) {

        if (ch >= 'A' && ch <= 'Z')
            ch = (char)(ch + 32);

        if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                return 1; 
            else
                return 2; 
        }
        return 0;
    }

   
    public static int[] countVC(String text) {

        int vowels = 0, consonants = 0;

        for (int i = 0; i < text.length(); i++) {
            int type = checkChar(text.charAt(i));

            if (type == 1)
                vowels++;
            else if (type == 2)
                consonants++;
        }

        return new int[]{vowels, consonants};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        int[] result = countVC(text);

        System.out.println("Vowels: " + result[0]);
        System.out.println("Consonants: " + result[1]);

        
    }
}