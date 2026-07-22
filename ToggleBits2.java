import java.util.*;
public class ToggleBits2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int mask=1;
        while(mask<=n){
            mask=mask<<1;
        }
        mask=mask-1;
        System.out.println(n^mask);
    }
}
