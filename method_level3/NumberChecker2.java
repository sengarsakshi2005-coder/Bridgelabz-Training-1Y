import java.util.*;

class NumberChecker {

    
    public static int countDigits(int num) {
        int count = 0;
        while (num != 0) {
            count++;
            num /= 10;
        }
        return count;
    }

    public static int[] getDigitsArray(int num) {
        int count = countDigits(num);
        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = num % 10;
            num /= 10;
        }

        return digits;
    }

    
    public static int sumOfDigits(int[] digits) {
        int sum = 0;
        for (int d : digits) {
            sum += d;
        }
        return sum;
    }

    
    public static double sumOfSquares(int[] digits) {
        double sum = 0;
        for (int d : digits) {
            sum += Math.pow(d, 2);
        }
        return sum;
    }

    
    public static boolean isHarshad(int num, int[] digits) {
        int sum = sumOfDigits(digits);
        return num % sum == 0;
    }

    
    public static int[][] digitFrequency(int[] digits) {
        int[][] freq = new int[10][2];

        
        for (int i = 0; i < 10; i++) {
            freq[i][0] = i;
            freq[i][1] = 0;
        }

        
        for (int d : digits) {
            freq[d][1]++;
        }

        return freq;
    }
}

public class Main {
    public static void main(String[] args) {

        int number = 21;

        
        int count = NumberChecker.countDigits(number);
        System.out.println("Digit Count: " + count);

        
        int[] digits = NumberChecker.getDigitsArray(number);
        System.out.println("Digits Array: " + Arrays.toString(digits));

        int sum = NumberChecker.sumOfDigits(digits);
        System.out.println("Sum of Digits: " + sum);

        
        double squareSum = NumberChecker.sumOfSquares(digits);
        System.out.println("Sum of Squares of Digits: " + squareSum);

        
        boolean harshad = NumberChecker.isHarshad(number, digits);
        System.out.println("Is Harshad Number: " + harshad);

        
        int[][] freq = NumberChecker.digitFrequency(digits);
        System.out.println("Digit Frequency:");

        for (int i = 0; i < freq.length; i++) {
            if (freq[i][1] > 0) {
                System.out.println("Digit " + freq[i][0] + " -> " + freq[i][1]);
            }
        }
    }
}