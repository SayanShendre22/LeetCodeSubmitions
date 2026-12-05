class Solution {
    public String resultingString(String s) {
        Stack<Integer> st = new Stack<>();

        for (char ch : s.toCharArray()) {
            int c = ch - 'a';

            if (st.isEmpty()) {
                st.push(c);
                continue;
            }

            if ((st.peek() + 1) % 26 == c ||
                st.peek() == (c + 1) % 26) {
                st.pop();
            } else {
                st.push(c);
            }
        }

        StringBuilder ans = new StringBuilder();

        for (int i : st) {
            ans.append((char) (i + 'a'));
        }

        return ans.toString();
    }
}