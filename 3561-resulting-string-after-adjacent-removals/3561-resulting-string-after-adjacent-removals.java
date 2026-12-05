class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (st.length() > 0) {
                int a = st.charAt(st.length() - 1) - 'a';
                int b = ch - 'a';

                if ((a + 1) % 26 == b || (b + 1) % 26 == a) {
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }

            st.append(ch);
        }

        return st.toString();
    }
}