import java.util.*;
public class SecondLargest2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int large=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            if(x>large){
                second=large;
                large=x;
            }
            else if(x>second && x!=large){
                second=x;
            }
        }
        System.out.println(second);
    }
}
