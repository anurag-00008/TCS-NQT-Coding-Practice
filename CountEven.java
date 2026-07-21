import java.util.*;
public class CountEven{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int even=0;
        int odd=0;
        for(int i=0;i<n;i++){
            int num=sc.nextInt();
            if(num%2==0){
                even++;
            }
            else{
                odd++;
            }
            
        }
        System.out.println("No is Even is"+even);
        System.out.println("No is Odd is"+odd);
        sc.close();
    }
}
