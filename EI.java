import java.util.*;
public class EI {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int ts=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            ts+=arr[i];
        }
        int ls=0;
        int ei=-1;
        for(int i=0;i<n;i++){
            int rs=ts-ls-arr[i];
            if(ls==rs){
                ei=i;
                break;
            } 
            ls+=arr[i];
        }
        System.out.println("Equilibrium Index:"+ei);
    }
}
