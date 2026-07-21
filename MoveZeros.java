import java.util.Scanner;

public class MoveZeros {

    public static void moveZeros(int[] arr, int n) {

        int j = 0; // Position for non-zero elements

        // Pass 1: Move non-zero elements
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[j] = arr[i];
                j++;
            }
        }

        // Pass 2: Fill remaining positions with zeros
        while (j < n) {
            arr[j] = 0;
            j++;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.print("Enter elements: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        moveZeros(arr, n);

        System.out.println("Array after moving zeros:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
