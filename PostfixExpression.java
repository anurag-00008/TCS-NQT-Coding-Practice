import java.util.*;

public class PostfixExpression {

    static class MyStack {

        int[] stack;
        int top;

        MyStack(int size) {
            stack = new int[size];
            top = -1;
        }

        void push(int value) {
            stack[++top] = value;
        }

        int pop() {
            return stack[top--];
        }

        boolean isEmpty() {
            return top == -1;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String expression = sc.nextLine();

        String[] tokens = expression.split(" ");

        MyStack stack = new MyStack(tokens.length);

        for (int i = 0; i < tokens.length; i++) {

            String token = tokens[i];

            if (token.equals("+") ||
                token.equals("-") ||
                token.equals("*") ||
                token.equals("/")) {

                int second = stack.pop();
                int first = stack.pop();

                int result;

                if (token.equals("+"))
                    result = first + second;

                else if (token.equals("-"))
                    result = first - second;

                else if (token.equals("*"))
                    result = first * second;

                else
                    result = first / second;

                stack.push(result);
            }
            else {
                stack.push(Integer.parseInt(token));
            }
        }

        System.out.println(stack.pop());
    }
}