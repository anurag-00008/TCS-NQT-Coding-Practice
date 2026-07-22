import java.util.*;
public class MoveZerostoEnd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int id=0;
        for(int x:arr){
            if(x!=0){
                arr[id++]=x;
            }
        }
        while(id<n){
            arr[id++]=0;
        }
        for(int x:arr){
            System.out.print(x+" ");
        }
    }
}
