package binarytree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class Flatten {
    public static void flatten(TreeNode root){
      List<TreeNode> list = new ArrayList<>();
      preOreder(root,list);
      TreeNode cur = root;
      for(int i=1;i<=list.size()-1;i++){
          TreeNode next = list.get(i);
          cur.left = null;
          cur.right = next;
          cur = next;
      }
    }
    public static void preOreder(TreeNode root,List<TreeNode>list){
        if(root==null)return;
        list.add(root);
        preOreder(root.left,list);
        preOreder(root.right,list);
    }
    public static void flatten2(TreeNode root){
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur=root;
        TreeNode pre = null;
        stack.push(root);
        while(!stack.isEmpty()&&root!=null){
            cur = stack.pop();

            if(cur.right!=null)stack.push(cur.right);
            if(cur.left!=null)stack.push(cur.left);

            if(pre!=null){
                pre.left = null;
                pre.right = cur;
            }
            pre = cur;
        }
    }

    public static void main(String[] args) {
        TreeNode node2 = new TreeNode(2, new TreeNode(1), new TreeNode(3));
        TreeNode node6 = new TreeNode(6, new TreeNode(5), new TreeNode(7));
        TreeNode node10 = new TreeNode(10, new TreeNode(9), null);

        TreeNode node4 = new TreeNode(4, node2, node6);
        TreeNode node11 = new TreeNode(11, node10, new TreeNode(12));

        TreeNode root = new TreeNode(8, node4, node11);
        flatten2(root);
    }
}
