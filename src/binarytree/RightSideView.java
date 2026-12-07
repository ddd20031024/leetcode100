package binarytree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class RightSideView {
    public static List<Integer> rightSideView(TreeNode root) {
        Deque<TreeNode> deque = new ArrayDeque<>();
        List<Integer> list = new ArrayList<>();
        deque.add(root);
        while(!deque.isEmpty()){
            int size = deque.size();
            for(int i=0;i<size;i++){
                TreeNode node = deque.pop();
                if(node.left!=null) deque.add(node.left);
                if(node.right!=null)deque.add(node.right);
                if(i==size-1){
                    list.add(node.val);
                }
            }
        }
        return list;
    }

    public static void main(String[] args) {
        TreeNode node2 = new TreeNode(2, new TreeNode(1), new TreeNode(3));
        TreeNode node6 = new TreeNode(6, new TreeNode(5), new TreeNode(7));
        TreeNode node10 = new TreeNode(10, new TreeNode(9), null);

        TreeNode node4 = new TreeNode(4, node2, node6);
        TreeNode node11 = new TreeNode(11, node10, new TreeNode(12));

        TreeNode root = new TreeNode(8, node4, node11);
        List<Integer> integers = rightSideView(root);
        System.out.println(integers);
    }
}
