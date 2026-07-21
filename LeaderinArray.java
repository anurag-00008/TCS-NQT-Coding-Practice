import java.util.*;
public class LeaderinArray{
    public static void leaders(int arr[],int n){
        int max=arr[n-1];
        System.out.println("Leaders:");
        System.out.println(max+"");
        for(int i=n-2;i>=0;i--){
            if(arr[i]>max){
                max = arr[i];
                System.out.println("Value = " + max + ", Index = " + i);
            }
        }
        System.out.println();

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of elements:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        leaders(arr,n);
        sc.close();
    }
}