import java.util.*;
public class IntoPo {
    static class MyStack{
        char[] stack;
        int top;

        MyStack(int size){
            stack=new char[size];
            top=-1;
        }
        void push(char ch){
            stack[++top]=ch;
        }
        char pop(){
            return stack[top--];
        }
        char peek(){
            return stack[top];
        }
        boolean isEmpty(){
            return top==-1;
        }
    }
    static int precedence(char ch){
        if(ch=='^'){
            return 3;
        }
        if(ch=='*'||ch=='/'){
            return 2;
        }
        if(ch=='+'||ch=='-'){
            return 1;
        }
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String ex=sc.nextLine();
        MyStack stack=new MyStack(ex.length());
        String result="";
        for(int i=0;i<ex.length();i++){
            char ch=ex.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                result+=ch;
            }
            else if(ch=='('){
                stack.push(ch);
            }
            else if(ch==')'){
                while(!stack.isEmpty() && stack.peek()!='('){
                    result+=stack.pop();
                }
                stack.pop();
            }
            else{
                while(!stack.isEmpty() && stack.peek()!='(' && precedence(stack.peek())>=precedence(ch)){
                    result+=stack.pop();
                }
                stack.push(ch);
            }
        }
        while(!stack.isEmpty()){
            result+=stack.pop();
        }
        System.out.println(result);
    }
}
