class Solution {
    public boolean isPrefixString(String s, String[] words) {
        for (String str : words) {
            if (s.length() == 0)
                return true;

            if (s.startsWith(str))
                s = s.substring(str.length());
            else
                return false;
        }
        return s.length() == 0;
    }
}