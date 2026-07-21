import java.util.*;
public class ReverseS{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String res="";
        for(char c:s.toCharArray()){
            res=c+res;
        }
        System.out.println("Reversed String:"+res);
    }
}