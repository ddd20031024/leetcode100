package binarytree;

import java.util.ArrayDeque;
import java.util.Deque;

public class BuildTree {
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || preorder.length == 0) {
            return null;
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        int n = preorder.length;
        TreeNode root = new TreeNode(preorder[0]);
        TreeNode preN = root;
        stack.push(root);
        int inorderIndex=0; //中序序遍历的下一个位置
        for(int i=1;i<n;i++){
            int preorderVal = preorder[i];
            TreeNode node = stack.peek();
            if(node.val!=inorder[inorderIndex]){
                 node.left = new TreeNode(preorderVal);
                 stack.push(node.left);
            }else{
                while(!stack.isEmpty()&&stack.peek().val==inorder[inorderIndex]){
                    node = stack.pop();
                    inorderIndex++;
                }
                node.right = new TreeNode(preorderVal);
                stack.push(node.right);
            }
        }
        return root;
    }
}
