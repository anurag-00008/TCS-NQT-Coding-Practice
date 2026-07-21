import java.util.*;
public class LongestWord {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String[] words=s.trim().split("\\s+");
        String longest="";
        for(int i=0;i<words.length;i++){
            if(words[i].length()>longest.length()){
                longest=words[i];
}

        }
        System.out.println("Longest word is:"+longest);
    }
}
