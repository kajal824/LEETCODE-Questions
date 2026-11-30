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
import java.util.HashMap;

class Solution {
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            mp.put(inorder[i], i);
        }
        return sol(0, inorder.length - 1, inorder, 0, postorder.length - 1, postorder, mp);
    }

    public TreeNode sol(int in, int inend, int[] inorder, int pin, int pend, int[] postorder, HashMap<Integer, Integer> mp) {
        if (in > inend || pin > pend) {
            return null;
        }

        TreeNode root = new TreeNode(postorder[pend]);
        int indx = mp.get(postorder[pend]);
        int left = indx - in;

        root.left = sol(in, indx - 1, inorder, pin, pin + left - 1, postorder, mp);
        root.right = sol(indx + 1, inend, inorder, pin + left, pend - 1, postorder, mp);

        return root;
    }
}
