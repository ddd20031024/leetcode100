package binarytree;

import java.util.*;

public class LowestCommonAncestor {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null||root==p||root==q)
            return root;
        TreeNode left = lowestCommonAncestor(root.left,p,q);
        TreeNode right = lowestCommonAncestor(root.right,p,q);

        if(left!=null&&right!=null){
            return root;
        }
        return left!=null?left:right;
    }
    public TreeNode lowestCommonAncestor2(TreeNode root, TreeNode p, TreeNode q) {
        Map<TreeNode,TreeNode> partent = new HashMap<>();//(子节点，父节点)
        Deque<TreeNode> stack = new ArrayDeque<>();
        partent.put(root,null);
        stack.push(root);
        while(!partent.containsKey(p)||!partent.containsKey(q)){
            TreeNode node = stack.pop();
            if(node.left!=null){
                stack.push(node.left);
                partent.put(node.left,node);
            }
            if(node.right!=null){
                stack.push(node.right);
                partent.put(node.right,node);
            }
        }
        Set<TreeNode> ancestor = new HashSet<>();
        //p这一条线的父节点全部装入 ancestor
        for(TreeNode node =p;node!=null;node = partent.get(node)){
            ancestor.add(node);
        }
        TreeNode node = q;
        while(!ancestor.contains(node)){
            node = partent.get(node);
        }
        return node;
    }
}
