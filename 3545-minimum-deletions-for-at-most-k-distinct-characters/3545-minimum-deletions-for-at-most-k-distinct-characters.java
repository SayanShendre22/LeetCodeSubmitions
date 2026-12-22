class Solution {
    public int minDeletion(String s, int k) {
        int[] ch = new int[26];
        int dis = 0;
        for (char c : s.toCharArray()) {
            if (ch[c - 'a'] == 0) {
                dis++;
                ch[c - 'a'] = 1;
            } else {
                ch[c - 'a'] += 1;
            }
        }

        if (dis == k) {
            return 0;
        } else {
            Arrays.sort(ch);
            int rem = dis - k;
            int ans = 0;
            for (int i = 0; i < 26 && rem > 0; i++) {
                if (ch[i] == 0)
                    continue;
                ans += ch[i];
                rem--;
            }

            return ans;
        }
    }
}