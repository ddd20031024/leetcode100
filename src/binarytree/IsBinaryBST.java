package binarytree;

import java.util.Deque;
import java.util.LinkedList;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
public class IsBinaryBST {



    public static boolean isValidBST(TreeNode root) {

          return valid(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
    public static boolean valid(TreeNode cur,Long lower,long upper){
        if(cur==null){
          return true;
        }
        if(cur.val<=lower || cur.val>=upper){
            return  false;
        }
        return valid(cur.left, lower,(long) cur.val)&valid(cur.right,(long) cur.val,upper);
    }
    public static boolean isValidBST2(TreeNode root) {
        Deque<TreeNode> stack = new LinkedList<TreeNode>();
        double inorder = -Double.MAX_VALUE;

        while (!stack.isEmpty() || root != null) {
            while (root != null) {
                stack.push(root);
                root = root.left;
            }
            root = stack.pop();
            // 如果中序遍历得到的节点的值小于等于前一个 inorder，说明不是二叉搜索树
            if (root.val <= inorder) {
                return false;
            }
            inorder = root.val;
            root = root.right;
        }
        return true;
    }



    public static void main(String[] args) {
        TreeNode node2 = new TreeNode(2, new TreeNode(1), new TreeNode(3));
        TreeNode node6 = new TreeNode(6, new TreeNode(5), new TreeNode(7));
        TreeNode node10 = new TreeNode(10, new TreeNode(9), null);

        TreeNode node4 = new TreeNode(4, node2, node6);
        TreeNode node11 = new TreeNode(11, node10, new TreeNode(12));

        TreeNode root = new TreeNode(8, node4, node11);
        boolean validBST = isValidBST2(root);

    }

}
