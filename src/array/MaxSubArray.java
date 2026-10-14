package array;

import java.util.HashMap;
import java.util.Map;

import static java.lang.Math.max;

public class MaxSubArray {
    public int maxSubArray(int[] nums){
        int[] sum = new int[nums.length];
        int max_sub_sum=Integer.MIN_VALUE;
        int current_sum = nums[0];
        for(int i=1;i<nums.length;i++){
            if(current_sum+nums[i]<nums[i]){
                current_sum=nums[i];
            }else{
                current_sum += nums[i];
            }
            max_sub_sum = max(max_sub_sum,current_sum);
        }
        return max_sub_sum;
    }

    public static void main(String[] args) {

    }
}
