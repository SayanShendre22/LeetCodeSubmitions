/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<TreeNode> allPossibleFBT(int n) {
        if (n % 2 == 0) {
            return new ArrayList<TreeNode>();
        }

        if (n == 1) {
            ArrayList<TreeNode> base = new ArrayList<>();
            base.add(new TreeNode(0));
            return base;
        }

        List<TreeNode> ans = new ArrayList<>();
        for (int i = 1; i < n; i += 2) {
            List<TreeNode> Left = allPossibleFBT(i);
            List<TreeNode> Right = allPossibleFBT(n - i - 1);

            for (TreeNode L : Left) {
                for (TreeNode R : Right) {
                    TreeNode root = new TreeNode(0);
                    root.left = L;
                    root.right = R;
                    ans.add(root);
                }
            }
        }
        return ans;
    }
}