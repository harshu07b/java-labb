import java.util.Scanner;
import java.util.Stack;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (st.empty()) {
                st.push(ch);
            }
            else if (st.peek() == ch) {
                st.pop();
            }
            else {
                st.push(ch);
            }
        }
        String ans = "";
        while (!st.empty()) {
            ans = st.pop() + ans;
        }
        System.out.println(ans);
        sc.close();
    }
}
