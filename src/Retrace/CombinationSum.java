package Retrace;

import java.util.ArrayList;
import java.util.List;



public class CombinationSum {
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> path = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        int sum=0;
        int start=0;
        backtrace(candidates,target,path,start,res,sum);
        return res;
    }
    public static void backtrace(int[] candidates,int target,List<Integer> path,
                                 int start,List<List<Integer>> res,int sum){
        if(sum==target){
            res.add(new ArrayList<>(path));
            return;
        } else if (sum>target) {
            return;
        }
        for(int i=start;i<candidates.length;i++){
            path.add(candidates[i]);
            backtrace(candidates,target,path,i,res,sum+candidates[i]);
            path.removeLast();
        }
    }
    public static void main(String[] args) {
        int[] candidates = {2,3,6,7};
        int target = 7;
        List<List<Integer>> lists = combinationSum(candidates, target);
        System.out.println(lists);
    }
}
