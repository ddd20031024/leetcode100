package DP;

public class MaxProduct {
    public static int maxProduct(int[] nums){
        int maxEnd = nums[0];
        int minEnd = nums[0];
        int ans = nums[0];
        for(int i=1;i<nums.length;i++){
            int x= nums[i];
            int maxPre = maxEnd;
            int minPre = minEnd;
            maxEnd = Math.max(x,
                    Math.max(maxPre*x,minPre*x));
            minEnd = Math.min(x,
                    Math.min(maxPre*x,minPre*x));
            ans = Math.max(maxEnd,ans);
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {-4, -3, -2};
        int maxProduct = maxProduct(nums);
        System.out.println(maxProduct);
    }
}
