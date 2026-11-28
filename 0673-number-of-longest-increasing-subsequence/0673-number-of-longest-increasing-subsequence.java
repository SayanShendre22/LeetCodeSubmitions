class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        if (n == 0) return 0;
        int[] dp = new int[n];
        int[] cnt = new int[n];
        Arrays.fill(dp, 1);
        Arrays.fill(cnt, 1);

        int max = 1;
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (nums[i] > nums[j]) {
                    if (dp[j] + 1 > dp[i]) {
                        cnt[i] = cnt[j];
                        dp[i] = dp[j] + 1;
                    } else if (dp[j] + 1 == dp[i]) {
                        cnt[i]+=cnt[j];
                    }
                }
            }
            max = Math.max(max, dp[i]);
        }
        int res = 0;

        for (int i = 0; i < n; i++) {
            if (dp[i] == max) {
                res += cnt[i];
            }
        }
        return res;
    }
}