import java.util.*;
public class MatrixPalindrome{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int rows=sc.nextInt();
        int cols=sc.nextInt();
        int[][] matrix=new int[rows][cols];
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                matrix[i][j]=sc.nextInt();
                int num=matrix[i][j];
                int or=num;
                int reverse=0;
                while(num>0){
                int digit=num%10;
                reverse=reverse*10+digit;
                num/=10;
                }
                if(or==reverse){
                    System.out.println(or+" ");
                }
            }
        }
        
    }
}