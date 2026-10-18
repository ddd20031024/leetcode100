package skill;

import java.util.Arrays;

public class NextPermutation {
    public int[] nextPermutation(int[] nums){
        int i = nums.length -2;
        while(i>=0&&nums[i]>=nums[i+1]){
           i--;
        }
        if(i>=0){
            int j = nums.length -1;
            while(nums[j]<=nums[i]){
                j--;
            }
            swap(nums,i,j);
        }
        reverse(nums,i+1);
        return nums;
    }
    public void swap(int []nums,int i,int j){
        int temp = nums[i];
        nums[i]  = nums[j];
        nums[j] = temp ;
    }
    public void reverse(int[] nums,int start){
           int end = nums.length-1;
           while(start<end){
               swap(nums,start,end);
               start++;
               end--;
           }
    }
    public static void main(String[] args) {
        int[] nums={5,6,3,4,2,1};
        NextPermutation nextPermutation = new NextPermutation();
        int[] permutation = nextPermutation.nextPermutation(nums);
        System.out.println(Arrays.toString(permutation));
    }
}
