package DP;

import java.util.Arrays;

public class CanPartition {
    public static boolean canPartition(int[] nums) {
        if(nums.length<=1){
            return false;
        }
        int sum=0;
        for(int num:nums){
            sum+=num;
        }
        if(sum%2!=0){
            return false;
        }
        int target = sum/2;
        boolean dp[] = new boolean[target+1];
        dp[0] = true;
        for(int num:nums)
            for(int j=target;j>=num;j--){
                dp[j] = dp[j] || dp[j-num];
            }
        return dp[target];
    }

    public static void main(String[] args) {

    }
}
