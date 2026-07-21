import java.util.*;
public class Knapsack {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] weight=new int[n];
        int[] value=new int[n];
        for(int i=0;i<n;i++){
            weight[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++){
            value[i]=sc.nextInt();
        }
        int c=sc.nextInt();
        int[][] dp=new int[n+1][c+1];
        for(int i=1;i<=n;i++){
            for(int w=1;w<=c;w++){
                if(weight[i-1]<=w){
                    dp[i][w]=Math.max(value[i-1]+dp[i-1][w-weight[i-1]],dp[i-1][w]);
                }
                else{
                    dp[i][w]=dp[i-1][w];
                }
            }
        }
        System.out.print(dp[n][c]+" ");
        sc.close();
    }
}
