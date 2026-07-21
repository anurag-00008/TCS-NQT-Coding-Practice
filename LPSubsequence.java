import java.util.*;

public class LPSubsequence {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        if (s.isEmpty()) {
            System.out.println("0");
            return;
        }

        int n = s.length();

        int[][] dp = new int[n][n];

        // Every single character is a palindrome
        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
        }

        // Fill from right to left
        for (int i = n - 1; i >= 0; i--) {

            for (int j = i + 1; j < n; j++) {

                if (s.charAt(i) == s.charAt(j)) {

                    if (j - i == 1) {
                        dp[i][j] = 2;
                    } else {
                        dp[i][j] =
                            dp[i + 1][j - 1] + 2;
                    }

                } else {

                    dp[i][j] = Math.max(
                        dp[i + 1][j],
                        dp[i][j - 1]
                    );
                }
            }
        }

        System.out.println(dp[0][n - 1]);
    }
}