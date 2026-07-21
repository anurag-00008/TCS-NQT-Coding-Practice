import java.util.*;
public class LCSubstringDP {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        int n=s1.length();
        int m=s2.length();
        int[][] dp=new int[n+1][m+1];
        int max=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(s1.charAt(i)==s2.charAt(j)){
                    dp[i+1][j+1]=dp[i][j]+1;
                    max=Math.max(max,dp[i+1][j+1]);
                }
                else{
                    dp[i+1][j+1]=0;
                }
            }
        }
        System.out.println(max);
        sc.close();
    }
}
