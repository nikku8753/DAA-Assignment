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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
      //  if(subRoot==null )return true;
        if(root==null )return false;
        if(root.val==subRoot.val && subRoot(root,subRoot)){
        return true;
        //return true;
        }
        return (isSubtree(root.left,subRoot) || isSubtree(root.right,subRoot));
    }
    private boolean subRoot(TreeNode root,TreeNode subRoot){
        if(root==null && subRoot==null )return true;
        //else return false;
        if(root==null || subRoot==null || root.val!=subRoot.val)return false;
       return subRoot(root.left,subRoot.left) && subRoot(root.right,subRoot.right);

    }
}