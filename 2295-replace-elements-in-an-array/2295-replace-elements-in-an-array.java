class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++)
            map.put(nums[i], i);

        for (int[] op : operations) {
            int a = op[0];
            int b = op[1];
            if (map.containsKey(a)) {
                int idx = map.get(a);
                map.remove(a);
                map.put(b, idx);
            }
        }

        for (int i : map.keySet()) {
            nums[map.get(i)] = i;
        }

        return nums;
    }
}