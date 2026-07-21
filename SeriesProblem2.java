import java.util.*;
public class SeriesProblem2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long total=0;
        long term=1;
        for(int i=1;i<=n;i++){
            total+=term;
            term*=2;
        }
        System.out.println("Total:"+total);
    }
}