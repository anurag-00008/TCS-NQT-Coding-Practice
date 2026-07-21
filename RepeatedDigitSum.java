import java.util.Scanner;

public class RepeatedDigitSum {

    // Function to calculate the sum of digits
    public static int digitSum(int n) {
        int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n = n / 10;
        }

        return sum;
    }

    // Function to return the final single digit
    public static int singleDigit(int n) {

        if (n == 0)
            return 0;

        if (n % 9 == 0)
            return 9;

        return n % 9;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter N: ");
        int N = sc.nextInt();

        System.out.print("Enter R: ");
        int R = sc.nextInt();

        if (R == 0) {
            System.out.println(0);
            sc.close();
            return;
        }

        int sum = digitSum(N);

        int result = sum * R;

        System.out.println(singleDigit(result));

        sc.close();
    }
}