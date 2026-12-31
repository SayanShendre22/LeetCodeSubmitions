class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int[] nodes = new int[n + 2];

        for (int[] e : edges) {
            int a = e[0];
            int b = e[1];
            nodes[a]++;
            nodes[b]++;
        }

        for (int i = 0; i <= n+1; i++) {
            if (nodes[i] == n)
                return i;
        }
        return -1;
    }
}