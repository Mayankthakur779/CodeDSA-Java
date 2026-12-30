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
    public static int height(TreeNode root){
        if (root==null) return -1;
        int rootleft= height(root.left);
        int rootright = height(root.right);
        return 1+ Math.max(rootleft,rootright);

    }
    public boolean isBalanced(TreeNode root) {
        if(root == null) return true;

        int rootleft= height(root.left);
        int rootright = height(root.right);

        if (Math.abs(rootleft-rootright) > 1) return false;

        return isBalanced(root.left) && isBalanced(root.right);
    }
}
