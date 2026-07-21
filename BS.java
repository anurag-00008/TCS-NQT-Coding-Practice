import java.util.*;
public class BS {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter key to search:");
        int key=sc.nextInt();
        int low=0;
        int high=n-1;
        boolean found=false;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]==key){
                found=true;
                break;
            }
            else if(arr[mid]<key){
                low=mid+1;
            }
            else{
                high=mid+1;
            }
        }
        if(found){
            System.out.println("Element found!");
        }
        else{
            System.out.println("Element Not Found!");
        }
    }
}
