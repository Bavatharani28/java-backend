import java.util.*;

public class BracketBalancer {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the expression : ");
        String expression = sc.nextLine();
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (st.isEmpty() && (ch == ')' || ch == '}' || ch == ']')) {
                System.out.println("Unbalanced bracket");
                return;
            } else if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                char top = st.peek();
                if ((top == '(' && ch == ')') || (top == '{' && ch == '}') || (top == '[' && ch == ']')) {
                    st.pop();
                } else {
                    System.out.println("Unbalanced bracket");
                    return;
                }
            }
        }
        if (!st.isEmpty()) {
            System.out.println("Unbalanced bracket");
        } else {
            System.out.println("Balanced bracket");
        }
    }
}
