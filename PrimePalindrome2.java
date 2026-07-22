import java.util.*;
public class PrimePalindrome2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //Check Palindrome
        int original=n;
        int reverse=0;
        int temp=n;
        while(temp>0){
            int digit=temp%10;
            reverse=reverse*10+digit;
            temp=temp/10;
        }
        boolean palindrome=(original==reverse);

        //Check Prime
        boolean prime=true;
        if(n<2){
            prime=false;
        }
        for(int i=2;i*i<=n;i++){
            if (n%i==0){
                prime=false;
                break;
            }
        }
        //Final Result
        if(palindrome && prime){
            System.out.println("Given no is a Prime Palindrome!");
        }
        else{
            System.out.println("Given no is not Prime Palindrome!");
        }
        sc.close();
    }
}
