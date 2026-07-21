import java.util.*;
public class MaxProfit{
    public static int maxProfit(int[] prices,int n){
        if (n==0)
            return 0;
        int minPrice=prices[0];
        int maxProfit=0;
        for(int i=1;i<n;i++){
            int profit=prices[i]-minPrice;
            if(prices[i]<minPrice){
                minPrice=prices[i];
            }
            if(profit>maxProfit){
                maxProfit=profit;
            }
            
        }
        return maxProfit;
    }
     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of days: ");
        int n = sc.nextInt();

        int[] prices = new int[n];

        System.out.print("Enter stock prices: ");
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        int result = maxProfit(prices, n);

        System.out.println("Maximum Profit = " + result);

        sc.close();
    }
}
