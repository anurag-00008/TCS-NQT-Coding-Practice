import java.util.*;
public class StocksB {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int maxProfit=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int minPrice=arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]<minPrice){
                minPrice=arr[i];
            }
            int profit=arr[i]-minPrice;
            if(profit>maxProfit){
                maxProfit=profit;
            }
        }
        System.out.println(maxProfit);
    }
}
