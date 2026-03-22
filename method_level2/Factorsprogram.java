import java.util.Scanner;

public class FactorsProgram {

   
    static int[] findFactors(int num) {

        int count = 0;

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                factors[index] = i;
                index++;
            }
        }

        return factors;
    }

    static int sumFactors(int[] arr) {
        int sum = 0;
        for (int i : arr) {
            sum += i;
        }
        return sum;
    }

    
    static long productFactors(int[] arr) {
        long product = 1;
        for (int i : arr) {
            product *= i;
        }
        return product;
    }

    static double sumSquareFactors(int[] arr) {
        double sum = 0;
        for (int i : arr) {
            sum += Math.pow(i, 2);
        }
        return sum;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int[] factors = findFactors(num);

        System.out.println("Factors are:");
        for (int i : factors) {
            System.out.print(i + " ");
        }

        System.out.println("\nSum of factors = " + sumFactors(factors));
        System.out.println("Product of factors = " + productFactors(factors));
        System.out.println("Sum of squares of factors = " + sumSquareFactors(factors));
    }
}