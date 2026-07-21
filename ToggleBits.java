import java.util.Scanner;

public class ToggleBits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n == 0) {
            System.out.println(1);
            sc.close();
            return;
        }

        // Find MSB position
        int msb = (int)(Math.log(n) / Math.log(2));

        // Create mask
        int mask = (1 << (msb + 1)) - 1;

        // Toggle bits
        int result = n ^ mask;

        System.out.println("Result = " + result);

        sc.close();
    }
}
