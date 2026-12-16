
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        // Longest non-decreasing subarray ending at i
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest non-decreasing subarray starting at i
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {

            // Replace nums[i] and extend to the left
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Replace nums[i] and extend to the right
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Replace nums[i] and connect both sides
            if (i > 0 && i < n - 1 &&
                nums[i - 1] <= nums[i + 1]) {

                ans = Math.max(ans,
                    left[i - 1] + 1 + right[i + 1]);
            }
        }

        return ans;
    }
}
