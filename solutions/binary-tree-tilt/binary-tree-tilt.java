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
    private int totalTilt = 0;

    public int findTilt(TreeNode root) {
        subtreeSum(root);
        return totalTilt;
    }

    // Returns the sum of all node values in the subtree rooted at `node`,
    // while adding `node`'s own tilt to `totalTilt` along the way.
    private int subtreeSum(TreeNode node) {
        // Base case: an empty subtree has a value sum of 0.
        if (node == null) {
            return 0;
        }

        // Post-order step: compute left and right subtree sums first
        // so `node` has exact totals from both sides.
        int leftSum = subtreeSum(node.left);
        int rightSum = subtreeSum(node.right);

        // Node tilt is the absolute difference between left and right subtree sums.
        int tilt = Math.abs(leftSum - rightSum);
        totalTilt += tilt;

        // Return the full sum of this subtree to the parent node.
        return leftSum + rightSum + node.val;
    }
}