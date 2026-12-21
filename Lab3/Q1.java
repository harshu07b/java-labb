import java.util.Scanner;
import java.util.Stack;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String ans = "";
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            st.push(ch);
        }
        while (!st.empty()) {
            ans = ans + st.pop();
        }
        System.out.println(ans);
        sc.close();
    }
}