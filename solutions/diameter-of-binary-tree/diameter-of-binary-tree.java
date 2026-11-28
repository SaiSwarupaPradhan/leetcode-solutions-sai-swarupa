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
import java.util.ArrayList;
import java.util.List;
class Solution 
{
    public int maxDiameter=0;
    public int height(TreeNode root)
    {
        if(root==null)
            return -1;
        int l=height(root.left);
        int r=height(root.right);
        maxDiameter=Math.max(maxDiameter,l+r+2);
        return (1+Math.max(l,r));
        
    }
    public int diameterOfBinaryTree(TreeNode root) 
    {
        height(root);
        return maxDiameter;
    }
}
