import java.util.Stack;

public class LongestValidParentheses {

    public static int longestValidParentheses(String s) {

        int max = 0;
        Stack<Integer> st = new Stack<>();

        st.push(-1);

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                st.push(i);
            } else {
                st.pop();

                if (st.isEmpty()) {
                    st.push(i);
                } else {
                    int len = i - st.peek();

                    if (len > max) {
                        max = len;
                    }
                }
            }
        }

        return max;
    }

    public static void main(String[] args) {

        String s = ")()())";

        System.out.println(longestValidParentheses(s));
    }
}