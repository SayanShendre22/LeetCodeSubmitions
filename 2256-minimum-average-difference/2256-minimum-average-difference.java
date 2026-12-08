class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long tsum = 0;

        for (int i : nums) {
            tsum += i;
        }

        long pre = 0;
        long min = Long.MAX_VALUE;
        int minIdx = -1;

        for (int i = 0; i < n; i++) {
            pre += nums[i];

            long avg = 0;

            if (i == n - 1) {
                avg = pre / (i + 1);
            } else {
                avg = Math.abs(
                    pre / (i + 1) -
                    (tsum - pre) / (n - i - 1)
                );
            }

            if (avg < min) {
                min = avg;
                minIdx = i;
            }
        }

        return minIdx;
    }
}