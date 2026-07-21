import java.util.*;
public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        HashSet<Integer> set=new LinkedHashSet<Integer>();
        for(int i=0;i<n;i++){
            set.add(arr[i]);
        }
        for(int value:set){
            System.out.print(value+" ");
        }
        sc.close();
    }
}
