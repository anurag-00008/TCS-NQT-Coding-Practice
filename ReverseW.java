import java.util.*;
public class ReverseW {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    String[] word=s.trim().split("\\s+");
    for(int i=word.length-1;i>=0;i--){
        System.out.print(word[i]);
        if(i!=0){
            System.out.print(" ");
        }
    }
}
}
