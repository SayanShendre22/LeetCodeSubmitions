class Solution {
    int N;
    int[][] dir = new int[][] {
            { -1, -2 },
            { -1, 2 },
            { 1, -2 },
            { 1, 2 },
            { -2, -1 },
            { -2, 1 },
            { 2, -1 },
            { 2, 1 }
    };

    double[][][] dp;

    public double knightProbability(int n, int k, int row, int col) {
        N = n;
        dp = new double[n + 1][n + 1][101];
        for (double[][] a : dp) {
            for (double[] b : a) {
                Arrays.fill(b, -1);
            }
        }
        return prob(row, col, k);
    }

    public double prob(int r, int c, int k) {
        if (r < 0 || c < 0 || r >= N || c >= N) {
            return 0;
        }

        if (k == 0)
            return 1;

        if (dp[r][c][k] != -1) {
            return dp[r][c][k];
        }

        double ans = 0;
        for (int[] d : dir) {
            int nr = r + d[0];
            int nc = c + d[1];
            ans += (double) prob(nr, nc, k - 1);
        }

        return dp[r][c][k] = (double) ans / 8.0;
    }
}