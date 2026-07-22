import java.util.*;
public class MajorityElement {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int mfreq=0;
        int candidate=0;
        for(int num:arr){
            if(mfreq==0){
                candidate=num;
            }
            if(num==candidate){
                mfreq++;
            }
            else{
                mfreq--;
            }
        }
        System.out.println(candidate);
    }
}
