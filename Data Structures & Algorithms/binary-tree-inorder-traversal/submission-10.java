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

 /*
         if (root == null) return new ArrayList<>();

        List<Integer> inorderList = new ArrayList<>();

        List<Integer> leftTree = inorderTraversal(root.left);
        inorderList.addAll(leftTree); // basically a for loop for entire list

        inorderList.add(root.val);

        List<Integer> rightTree = inorderTraversal(root.right);
        inorderList.addAll(rightTree);

        return inorderList;
 */

class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> inorderList = new ArrayList<>();
        helperDfs(root, inorderList); // mutates my list
        return inorderList;

    }

    private void helperDfs(TreeNode current, List<Integer> result) {
        if (current == null) return;

        helperDfs(current.left, result);
        result.add(current.val);
        helperDfs(current.right, result);
    }
}