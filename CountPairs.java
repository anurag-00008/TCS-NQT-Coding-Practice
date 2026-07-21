import java.util.*;
public class CountPairs {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int odd = 0;
        int even = 0;
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            if(x%2==0){
                even++;
            }
            else{
                odd++;
            }
        }
        long answer=(long)odd*(odd-1)/2+(long)even*(even-1)/2;
        System.out.println(answer);
    }
}
