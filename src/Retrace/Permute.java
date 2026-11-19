package Retrace;

import java.util.ArrayList;
import java.util.List;

public class Permute {
    public static List<List<Integer>> permute(int[] nums) {
        boolean[] used = new boolean[nums.length]; //标记哪些数选过了
        List<Integer> path = new ArrayList<>(); //已经选过的组合
        List<List<Integer>> result = new ArrayList<>();
        backtrace(nums,used,path,result);
        return result;
    }
    public static void backtrace(int[] nums, boolean[] used,
                                 List<Integer> path, List<List<Integer>> result){
         if(path.size()==nums.length){
             result.add(new ArrayList<>(path));
             return;
         }
         for(int i=0;i<nums.length;i++){
             if(used[i])continue;
             //1.未标记的,加入path;
             path.add(nums[i]);
             used[i]=true;
             // 2. 递归：继续填下一个位置
             backtrace(nums,used,path,result);
             // 3. 撤销刚才的选择
             path.remove(path.size() - 1);
             used[i] = false;
         }

    }
    public static void main(String[] args) {
          int nums[] = {1,2,3};
          List<List<Integer>> list = permute(nums);
          System.out.println(list);

    }
}
