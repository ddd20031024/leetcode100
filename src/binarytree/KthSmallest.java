package binarytree;


public class KthSmallest {

    public static int kthSmallest(TreeNode root, int k) {
        int i=0;
        int[] array = new int[k];
        inOrder(root,array,k,i);
        return array[k-1];
    }
    public static int inOrder(TreeNode cur,int[] array,int k,int i){
        if (cur == null || i == k) {
            return i;
        }

        i = inOrder(cur.left, array, k, i);
        if (i == k) {
            return i;  // 左子树已经写满了 k 个数
        }

        array[i++] = cur.val;
        return inOrder(cur.right, array, k, i);
    }
}
