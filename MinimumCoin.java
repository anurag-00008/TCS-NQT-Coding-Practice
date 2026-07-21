import java.util.*;
public class MinimumCoin {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] coins=new int[n];
        for(int i=0;i<n;i++){
            coins[i]=sc.nextInt();
        }
        int a=sc.nextInt();
        int[] dp=new int[a+1];
        for(int i=1;i<=a;i++){
            dp[i]=a+i;
        }
        dp[0]=0;
        for(int i=1;i<=a;i++){
            for(int coin: coins){
                if(coin<=i){
                    dp[i]=Math.min(dp[i],dp[i-coin]+1);
                }
            }
        }
        if(dp[a]==a+1){
            System.out.println(-1);
        }
        else{
            System.out.println(dp[a]);
        }
    }
}
