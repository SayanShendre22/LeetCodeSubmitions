class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] bulb = new int[101];
        for (int n : bulbs) {
            if (bulb[n] == 0) {
                bulb[n] = 1;
            } else {
                bulb[n] = 0;
            }
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < 101; i++) {
            if (bulb[i] == 1) {
                ans.add(i);
            }
        }

        return ans;
    }
}