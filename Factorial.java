import java.util.*;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int fact=1;
        for(int i=1;i<=n;i++){
            int temp=fact;
            int count=1;
            while(count<i){
                fact+=temp;
                count++;
            }
        }
        System.out.println(fact);
    }
}
