package binarySearch;

import java.util.Arrays;

public class SearchRange {
    public int[] searchRange(int[] nums, int target) {
        return new int[] {findFirst(nums,target),findLast(nums,target)};
    }
    public int findFirst(int[] nums, int target){
        int r = nums.length -1;
        int l=0;
        int ans=-1;
        while(l<=r){
            int middle = l +(r-l)/2;
            if(nums[middle]>target){
                r = middle-1;
            } else if (nums[middle]<target) {
                l=middle+1;
            }else{
               ans=middle;
               r=middle-1;
            }
        }
        return ans;
    }
    public int findLast(int[] nums, int target){
        int r = nums.length -1;
        int l=0;
        int ans=-1;
        while(l<=r){
            int middle = l +(r-l)/2;
            if(nums[middle]>target){
                r = middle-1;
            } else if (nums[middle]<target) {
                l=middle+1;
            }else{
                ans=middle;
                l=middle+1;
            }
        }
        return ans;
    }
    public static void main(String[] args) {
         int [] nums ={5,7,7,8,8,10};
         SearchRange searchRange = new SearchRange();
        int[] range = searchRange.searchRange(nums, 8);
        System.out.println(Arrays.toString(range));
    }
}
