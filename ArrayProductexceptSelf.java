import java.util.*;
public class ArrayProductexceptSelf {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            int ls=1;
            for(int j=0;j<n;j++){
                if(i!=j){
                    ls=ls*arr[j];

                }
            }
            System.out.print(ls+" ");
}
}
}
