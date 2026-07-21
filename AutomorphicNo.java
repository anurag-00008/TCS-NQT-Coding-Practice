import java.util.*;
public class AutomorphicNo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        boolean autom=true;
        int temp=n;
        int square=n*n;
        while(temp>0){
            if(square % 10 != temp % 10){
                autom=false;
                break;
            }
            square/=10;
            temp/=10;
        }
        System.out.println(autom);
    }
}
