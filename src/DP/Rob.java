package DP;

public class Rob {
    public static int rob(int[] nums){
        //考虑前n个房子对多偷多少钱
        int[] dp = new int[nums.length+1];
        dp[1] = nums[0];
        dp[2] = Math.max(nums[0],nums[1]);
        for(int i=3;i<nums.length+1;i++){
            dp[i] = Math.max(dp[i-1],dp[i-2]+nums[i-1]);
        }
        return dp[nums.length];
    }

    public static void main(String[] args) {
        int[] nums = {1,2,4,9};
        int rob = rob(nums);
        System.out.println(rob);
    }
}
