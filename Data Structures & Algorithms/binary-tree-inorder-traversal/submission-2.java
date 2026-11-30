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
    public List<Integer> inorderTraversal(TreeNode root) {
        if (root == null) return new ArrayList<>();

        List<Integer> inorderList = new ArrayList<>();

        List<Integer> leftTree = inorderTraversal(root.left);
        inorderList.addAll(leftTree); // basically a for loop for entire list

        inorderList.add(root.val);

        List<Integer> rightTree = inorderTraversal(root.right);
        inorderList.addAll(rightTree);

        return inorderList;
    }
}