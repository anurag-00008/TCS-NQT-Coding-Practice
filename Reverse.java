import java.util.*;
public class Reverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Array Elements after Reverse:");
        for(int j=n-1;j>=0;j--){
            System.out.print(arr[j]+" ");
        }
        sc.close();
    }
}
