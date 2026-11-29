class Solution {
    int parent[];
    int rank[];

    public boolean[] friendRequests(int n, int[][] res, int[][] req) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;
        }

        boolean[] ans = new boolean[req.length];

        int idx = 0;

        for (int[] r : req) {
            int a = find(r[0]);
            int b = find(r[1]);

            if (a == b) {
                ans[idx++] = true;
                continue;
            }

            boolean valid = true;

            for (int[] re : res) {
                int x = find(re[0]);
                int y = find(re[1]);

                if ((a == x && b == y) || (a == y && b == x)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(a, b);
                ans[idx] = true;
            }
            idx++;
        }

        return ans;
    }

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int x, int y) {
        x = find(x);
        y = find(y);

        if (x == y)
            return;

        if (rank[x] < rank[y]) {
            parent[x] = y;
        } else if (rank[x] > rank[y]) {
            parent[y] = x;
        } else {
            parent[y] = x;
            rank[x]++;
        }

    }
}