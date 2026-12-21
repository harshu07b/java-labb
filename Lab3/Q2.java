import java.util.Scanner;
import java.util.Stack;

public class Q2 {
    static boolean isOpening(char ch) {
        return ch == '{' || ch == '(' || ch == '[';
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
    Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (isOpening(ch)) {
                st.push(ch);
            }
            else {
                if (st.empty()) {
                    System.out.println(false);
                    return;
                }

                char peek = st.peek();

                if ((peek == '(' && ch == ')') ||
                    (peek == '{' && ch == '}') ||
                    (peek == '[' && ch == ']')) {

                    st.pop();
                }
                else {
                    System.out.println(false);
                    return;
                }
            }
        }

        System.out.println(st.empty());
        sc.close();
    }
}
