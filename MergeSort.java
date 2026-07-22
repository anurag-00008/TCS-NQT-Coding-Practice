import java.util.*;
public class MergeSort{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int size = 1; size < n; size = size * 2) {

            for (int left = 0; left < n - 1; left += 2 * size) {

                int mid = Math.min(left + size - 1, n - 1);
                int right = Math.min(left + 2 * size - 1, n - 1);

                int[] temp = new int[right - left + 1];

                int i = left;
                int j = mid + 1;
                int k = 0;

                // Merge two sorted parts
                while (i <= mid && j <= right) {

                    if (arr[i] <= arr[j]) {
                        temp[k] = arr[i];
                        i++;
                    } else {
                        temp[k] = arr[j];
                        j++;
                    }

                    k++;
                }

                // Copy remaining left elements
                while (i <= mid) {
                    temp[k] = arr[i];
                    i++;
                    k++;
                }

                // Copy remaining right elements
                while (j <= right) {
                    temp[k] = arr[j];
                    j++;
                    k++;
                }

                // Copy back to original array
                for (int x = 0; x < temp.length; x++) {
                    arr[left + x] = temp[x];
                }
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}