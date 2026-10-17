package skill;

import java.util.Arrays;

public class NextPermutation {
    public int[] nextPermutation(int[] nums){
        int n = nums.length;
        if(n==1){
            return nums;
        }
        int l=n-2,r=n-1;
        int l_n=1;
        while(l>=0){
            if(nums[l]>=nums[r]) {
                l--;
                r--;
                l_n++;
            }else{
                int r_num = nums[n-1];
                for(int i=1;i<=l_n;i++){
                    nums[n-i] = nums[n-i-1];
                }
                nums[n-l_n-1] = r_num;
                break;
            }
        }
        if(l<0){
           l=0;
           r=n-1;
           while(l<r){
               int temp = nums[l];
               nums[l] = nums[r];
               nums[r] = temp;
               l++;
               r--;
           }
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] nums={5,6,3,4,2,1};
        NextPermutation nextPermutation = new NextPermutation();
        int[] permutation = nextPermutation.nextPermutation(nums);
        System.out.println(Arrays.toString(permutation));
    }
}
