import java.util.*;
public class NextGreaterElement{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Stack<Integer> stack=new Stack<Integer>();
        for(int i=n-1;i>=0;i--){
            while(!stack.isEmpty() && stack.peek() <= arr[i])
                stack.pop();

            if(stack.isEmpty())
                ans[i] = -1;
            else
                ans[i] = stack.peek();

            stack.push(arr[i]);
        }

        for(int x : ans)
            System.out.print(x + " ");
    }
}