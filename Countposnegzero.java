import java.util.*;
public class Countposnegzero{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int pos=0;
        int neg=0;
        int zero=0;
        for(int i=0;i<n;i++){
            int num=sc.nextInt();
            if(num>0){
                pos++;
            }
            if(num<0){
                neg++;
            }
            if(num==0){
                zero++;
            }
        }
        System.out.println("No. of Positive values:"+pos);
        System.out.println("No. of Negative values:"+neg);
        System.out.println("No. of Zero values:"+zero);
    }
}
