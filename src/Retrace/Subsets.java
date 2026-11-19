package Retrace;

import java.util.ArrayList;
import java.util.List;

public class Subsets {
    public static List<List<Integer>> subsets(int[] nums) {
        List<Integer> path = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        batcktrace(nums,0,path,res);
        return res;
    }
    public static void batcktrace(int nums[],int startIndex,List<Integer> path,
                                  List<List<Integer>>res){
        res.add(new ArrayList<>(path));


        for(int i=startIndex;i<nums.length;i++){
            path.add(nums[i]);

            batcktrace(nums,i+1,path,res);

            path.remove(path.size()-1);
        }

    }
    public static void main(String[] args) {
        int[] nums = {1,2,3};
        List<List<Integer>> subsets = subsets(nums);
        System.out.println(subsets);
    }
}
