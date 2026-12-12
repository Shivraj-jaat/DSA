class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < num.length(); i++) {
            char ch = num.charAt(i);
            // if (st.empty()) {
            //     st.push(ch);
            // } else if (st.peek() > ch && k > 0) {
            //     st.pop();
            //     st.push(ch);
            //     k--;
            // } else {
            //     st.push(ch);
            // }

            while(!st.empty() && st.peek() > ch && k > 0){
                st.pop();
                k--;
            }
            st.push(ch);
        }

        while (k > 0) {
            st.pop();
            k--;
        }

        StringBuilder sb = new StringBuilder();

        while (!st.empty()) {
            sb.append(st.pop());
        }
        sb.reverse();

            while (sb.length() > 0 && sb.charAt(0) == '0') {
                sb.deleteCharAt(0);
            }
        
        if (sb.length() == 0)
            return "0";
        else
            return sb.toString();

    }
}