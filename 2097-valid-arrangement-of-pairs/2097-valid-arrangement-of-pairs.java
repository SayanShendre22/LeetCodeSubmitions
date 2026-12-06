class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        int n = pairs.length;

        for (int[] pair : pairs) {
            int start = pair[0];
            int end = pair[1];

            adj.computeIfAbsent(start, k -> new ArrayDeque<>());
            adj.get(start).add(end);

            in.put(end, in.getOrDefault(end, 0) + 1);
            out.put(start, out.getOrDefault(start, 0) + 1);
        }

        List<Integer> res = new ArrayList<>();

        int startNode = -1;

        for (int node : out.keySet()) {
            if (out.get(node) == in.getOrDefault(node, 0) + 1) {
                startNode = node;
                break;
            }
        }

        if (startNode == -1) {
            startNode = pairs[0][0];
        }

        dfs(startNode, adj, res);

        int[][] result = new int[n][2];

        // Construct edges in reverse traversal order
        int idx = 0;

        for (int i = res.size() - 1; i >= 1; i--) {
            result[idx++] = new int[]{
                res.get(i),
                res.get(i - 1)
            };
        }

        return result;
    }

    public void dfs(int node, Map<Integer, Deque<Integer>> adj,
                    List<Integer> res) {

        Deque<Integer> nib = adj.get(node);

        while (nib != null && !nib.isEmpty()) {
            int nextNode = nib.pollFirst();
            dfs(nextNode, adj, res);
        }

        res.add(node);
    }
}