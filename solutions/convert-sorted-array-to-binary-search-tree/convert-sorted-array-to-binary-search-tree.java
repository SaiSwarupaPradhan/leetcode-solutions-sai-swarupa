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
class Solution 
{
    private TreeNode insert(TreeNode root, int val)
    {
        if(root==null)
            return new TreeNode(val);
        if(root.val>val)
            root.left=insert(root.left,val);
        else
            root.right=insert(root.right,val);
        return root;
       
    }
    private TreeNode insertRange(TreeNode root, int[] nums,int left, int right)
    {
        if(left>right) return root;
        int mid=left+(right-left)/2;
        root=insert(root,nums[mid]);
        root=insertRange(root,nums,left,mid-1);
        root=insertRange(root,nums,mid+1,right);
        return root;
    }
    public TreeNode sortedArrayToBST(int[] nums) 
    {
        return insertRange(null,nums,0,nums.length-1);
    }

}