import java.util.*;
public class SeriesProblem{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        long total = 0;
        int number = 1;
        int sumOfFour = 0;
        for(int i=1;i<=n;i++){
            if(i%5!=0){
                total+=number;
                sumOfFour+=number;
                number++;
            }
            else{
                total+=sumOfFour;
                sumOfFour=0;
            }
        }
        System.out.println("Total:"+total);
    }
}