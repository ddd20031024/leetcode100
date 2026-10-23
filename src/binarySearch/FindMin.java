package binarySearch;

public class FindMin {
    public static int findMin(int[] nums){
        int low = 0;
        int high = nums.length - 1;
        while (low < high) {
            int pivot = low + (high - low) / 2;
            if (nums[pivot] < nums[high]) {
                high = pivot;
            } else {
                low = pivot + 1;
            }
        }
        return nums[low];
    }

    public static void main(String[] args) {
       int nums[] = {4,5,6,7,-1,0,1,2,3,4};
        int min = findMin(nums);
        System.out.println(min);
    }
}
