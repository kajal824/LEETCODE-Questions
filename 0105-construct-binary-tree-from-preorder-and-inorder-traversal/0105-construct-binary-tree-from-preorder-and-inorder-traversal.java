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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            mp.put(inorder[i], i);
        }
        return sol(0, preorder.length - 1, preorder, 0, inorder.length - 1, inorder, mp);
    }

    public TreeNode sol(int pe, int pend, int[] preorder, int is, int iend, int[] inorder, HashMap<Integer, Integer> mp) {
        if (is > iend || pe > pend) {
            return null;
        }
        TreeNode root = new TreeNode(preorder[pe]);
        int inidx = mp.get(preorder[pe]);
        int numsleft = inidx - is;
        root.left = sol(pe + 1, pe + numsleft, preorder, is, inidx - 1, inorder, mp);
        root.right = sol(pe + numsleft + 1, pend, preorder, inidx + 1, iend, inorder, mp);
        return root;
    }
}
