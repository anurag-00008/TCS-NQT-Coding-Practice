import java.util.*;
public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int es=n*(n+1)/2;
        int as=0;
        for(int i=0;i<n-1;i++){
            as+=sc.nextInt();
        }
        int missingN=es-as;
        System.out.println("Missing Number:"+missingN);
        sc.close();
    }
}
