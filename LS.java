import java.util.*;
public class LS {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int key=sc.nextInt();
        boolean found=true;
        int id=-1;
        for(int i=0;i<n;i++){
            if(arr[i]==key){
                found=true;
                id=i;
                break;
            }
    }
    if(found){
                System.out.println(id+" position");
            }
            else{
                System.out.println("not found");
            }
        }
    
}

