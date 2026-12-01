package DP;

public class LengthOfLIS {
    public static int lengthOfLIS(int[] nums) {
        int[] dp = new int[nums.length];
        dp[0] = 1;
        int max=1;
        for(int i=1;i<nums.length;i++){
            dp[i] =1;
            for(int j=0;j<i;j++){
                if(nums[j]<nums[i]){
                    dp[i] = Math.max(dp[i],dp[j]+1);
                }
            }
            max = Math.max(max,dp[i]);
        }
        return max;
    }
    public static int lengthOfLIS2(int[] nums){
        int[] tails = new int[nums.length];
        int size = 1;
        for(int num:nums){
            int right=size;
            int left=0;
            while(left<right){
                int mid = left + (right-left)/2;
                if(tails[mid]>=num){
                    right = mid;
                }else{
                    left++;
                }
            }
            tails[left] = num;
            if(left==size){
                size++;
            }
        }
        return size;
    }

    public static void main(String[] args) {
        int[] nums = {10,9,2,5,3,7,101,18};
        int lengthOfLIS = lengthOfLIS(nums);
        System.out.println(lengthOfLIS);
    }
}
