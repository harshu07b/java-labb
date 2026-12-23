class Q3 {
    public String makeGood(String s) {
        Stack<Character> st = new Stack<>();
        for(int i = 0; i < s.length();i++ ){
            char ch = s.charAt(i);
            if(!st.isEmpty() && (st.peek() + 32 == ch || st.peek() -32 == ch)){
                  st.pop();
            }else{
                st.push(ch);
            }
            }
            String ans = "";

        while (!st.isEmpty()) {
            ans = st.pop() + ans;
        }

        return ans;

            }
        }


