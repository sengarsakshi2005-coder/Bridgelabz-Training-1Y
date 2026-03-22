import java.util.Scanner;

public class ShortestLongestWords {

    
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

        for (int i = 0; ; i++) {
            try {
                if (text.charAt(i) == ' ')
                    words++;
            } catch (Exception e) {
                break;
            }
        }

        String[] arr = new String[words];
        String temp = "";
        int index = 0;

        for (int i = 0; ; i++) {
            try {
                char ch = text.charAt(i);

                if (ch != ' ')
                    temp += ch;
                else {
                    arr[index++] = temp;
                    temp = "";
                }
            } catch (Exception e) {
                break;
            }
        }

        arr[index] = temp;
        return arr;
    }

    
    public static String[][] create2D(String[] words) {
        String[][] data = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            data[i][0] = words[i];
            data[i][1] = String.valueOf(findLength(words[i]));
        }
        return data;
    }

    // find shortest and longest
    public static String[] shortestLongest(String[][] data) {

        String shortest = data[0][0];
        String longest = data[0][0];

        int min = Integer.parseInt(data[0][1]);
        int max = min;

        for (int i = 1; i < data.length; i++) {
            int len = Integer.parseInt(data[i][1]);

            if (len < min) {
                min = len;
                shortest = data[i][0];
            }

            if (len > max) {
                max = len;
                longest = data[i][0];
            }
        }

        return new String[]{shortest, longest};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String text = sc.nextLine();

        String[] words = manualSplit(text);
        String[][] data = create2D(words);

        String[] result = shortestLongest(data);

        System.out.println("Shortest word: " + result[0]);
        System.out.println("Longest word: " + result[1]);

        
    }
}