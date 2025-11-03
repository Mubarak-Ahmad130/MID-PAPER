import java.util.Scanner;
import java.util.Stack;

public class InfixToPostfix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter infix equation");
        String infix = sc.nextLine();
        Stack<String> val = new Stack<>();
        Stack<Character> op = new Stack<>();

        for (int i = 0; i < infix.length(); i++) {
            char ch = infix.charAt(i);
            int ascii = (int) ch;

            if (ascii >= 48 && ascii <= 57) {
                val.push("" + ch);
            }
            else if (op.size() == 0 || ch == '(' || op.peek() == '(') {
                op.push(ch);
            }
            else if (ch == ')') {
                while (!op.isEmpty() && op.peek() != '(') {
                    String v2 = val.pop();
                    String v1 = val.pop();
                    char o = op.pop();
                    String t = v1 + v2 + o;
                    val.push(t);
                }
                if (!op.isEmpty()) op.pop();
            }
            else {
                if (val.size() >= 2 && !op.isEmpty() && op.peek() != '(') {
                    String v2 = val.pop();
                    String v1 = val.pop();
                    char o = op.pop();
                    String t = v1 + v2 + o;
                    val.push(t);
                }
                op.push(ch);
            }

            // handle * and / separately
            if (ch == '*' || ch == '/') {
                if (!op.isEmpty() && (op.peek() == '*' || op.peek() == '/')) {
                    if (val.size() >= 2) {
                        String v2 = val.pop();
                        String v1 = val.pop();
                        char o = op.pop();
                        String t = v1 + v2 + o;
                        val.push(t);
                    }
                    op.push(ch);
                } else {
                    op.push(ch);
                }
            }
        }

        while (val.size() > 1 && !op.isEmpty()) {
            String v2 = val.pop();
            String v1 = val.pop();
            char o = op.pop();
            String t = v1 + v2 + o;
            val.push(t);
        }

        String postfix = val.pop();
        System.out.println("Postfix expression: " + postfix);
    }
}

