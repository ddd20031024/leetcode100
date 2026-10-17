package skill;

import java.util.Arrays;

public class SortColors {

    public int[] sortColors(int[] nums){
        int p0=0,p1=0;
        int n = nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
                int temp = nums[i];
                nums[i] = nums[p1];
                nums[p1] = temp;
                p1++;
            }else if(nums[i]==0){
                int temp = nums[i];
                nums[i] = nums[p0];
                nums[p0] = temp;
                if(p0<p1){
                    temp = nums[i];
                    nums[i] = nums[p1];
                    nums[p1] = temp;
                }
                p0++;
                p1++;
            }

        }
        return nums;
    }

    public static void main(String[] args) {
        int []nums = {0,2,2,1,1,0};
        SortColors sortColors = new SortColors();
        int[] colors = sortColors.sortColors(nums);
        System.out.println(Arrays.toString(colors));
    }
}
