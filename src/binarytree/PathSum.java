package binarytree;

import java.util.HashMap;
import java.util.Map;

public class PathSum {
    public static int pathBruteForceSum(TreeNode root, int targetSum) {
        if(root == null){
            return 0;
        }
        return countFrom(root,targetSum)+
                pathBruteForceSum(root.left,targetSum)+
                pathBruteForceSum(root.right,targetSum);
    }
    public static int countFrom(TreeNode node,long remaining){
        if(node==null){
            return 0;
        }
        remaining -= node.val;
        int count = remaining == 0 ? 1 : 0;

        return count
                + countFrom(node.left, remaining)
                + countFrom(node.right, remaining);
    }
    public static int pathSum(TreeNode root, int targetSum) {
        Map<Long,Integer> map = new HashMap<>();
        map.put(0L,1);
        return dfs(root,map,0L,targetSum);
    }
    public static int dfs(TreeNode node,Map<Long,Integer> map,long prefixsum,int targetSum){
        if(node==null){
            return  0;
        }
        prefixsum+=node.val;
        //出现的次数
        int count = map.getOrDefault(prefixsum-targetSum,0);
        map.put(prefixsum,map.getOrDefault(prefixsum,0)+1);

        count+=dfs(node.left,map,prefixsum,targetSum);
        count+=dfs(node.right,map,prefixsum,targetSum);

        int frequency = map.get(prefixsum);
        if(frequency==1){
            map.remove(prefixsum);
        }else{
            map.put(prefixsum,frequency-1);
        }
        return count;
    }

    public static void main(String[] args) {
        TreeNode node3 = new TreeNode(3, new TreeNode(3), new TreeNode(-2));
        TreeNode node2 = new TreeNode(2, null, new TreeNode(1));
        TreeNode node5 = new TreeNode(5, node3, node2);

        TreeNode nodeMinus3 = new TreeNode(-3, null, new TreeNode(11));

        TreeNode root = new TreeNode(10, node5, nodeMinus3);
        pathSum(root,8);
    }

}
