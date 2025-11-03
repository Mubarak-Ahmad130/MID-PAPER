import java.util.Scanner;
import java.util.Stack;

public class InfixToPrefix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter infix equation");
        String infix = sc.nextLine();
        Stack<String> val = new Stack<>();
        Stack<Character> op = new Stack<>();

        for (int i = 0; i < infix.length(); i++) {
            char ch = infix.charAt(i);
            int ascii = (int) ch;

            if (ascii >= 48 && ascii <= 57) { // if digit
                val.push("" + ch);
            }
            else if (ch == '(') {
                op.push(ch);
            }
            else if (ch == ')') {
                while (!op.isEmpty() && op.peek() != '(') {
                    makeExpression(val, op);
                }
                if (!op.isEmpty()) op.pop(); // remove '('
            }
            else if (isOperator(ch)) {
                while (!op.isEmpty() && precedence(op.peek()) >= precedence(ch)) {
                    if (op.peek() == '(') break;
                    makeExpression(val, op);
                }
                op.push(ch);
            }
        }

        while (!op.isEmpty()) {
            makeExpression(val, op);
        }

        System.out.println("Prefix expression: " + val.pop());
    }

    // helper method to make one prefix expression safely
    static void makeExpression(Stack<String> val, Stack<Character> op) {
        if (val.size() < 2 || op.isEmpty()) return;
        String v2 = val.pop();
        String v1 = val.pop();
        char o = op.pop();
        val.push(o + v1 + v2);
    }

    static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
    }

    static int precedence(char ch) {
        if (ch == '+' || ch == '-') return 1;
        if (ch == '*' || ch == '/') return 2;
        return 0;
    }
}
