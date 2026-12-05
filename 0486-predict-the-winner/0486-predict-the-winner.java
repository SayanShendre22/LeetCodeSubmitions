class Solution {
    int dp[][];

    public boolean predictTheWinner(int[] nums) {
        dp = new int[nums.length][nums.length];
        for (int a[] : dp) {
            Arrays.fill(a, -1);
        }
        return solve(nums, 0, nums.length - 1) >= 0;
    }

    public int solve(int[] nums, int i, int j) {
        if (i > j)
            return 0;

        if (i == j)
            return nums[i];

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int takei = nums[i] - solve(nums, i + 1, j);
        int takej = nums[j] - solve(nums, i, j - 1);

        return dp[i][j] = Math.max(takei, takej);
    }
}