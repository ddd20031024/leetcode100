package Heap;

public class FindKthlargest {
    public static int findKthLargest(int[] nums, int k) {
        int heapSize = nums.length;
        buildMaxHeap(nums, heapSize);
        for (int i = nums.length - 1; i >= nums.length - k + 1; --i) {
            swap(nums, 0, i);
            --heapSize;
            maxHeap(nums, 0, heapSize);
        }
        return nums[0];


    }
    public static void buildMaxHeap(int[] nums, int heapSize) {
        for (int i = heapSize / 2 - 1; i >= 0; --i) {
            maxHeap(nums, i, heapSize);
        }
    }
    public static void maxHeap(int []nums ,int i,int heapSize){
        int left = 2*i +1;
        int right = 2*i +2;
        int largest =i;
        if(left<heapSize&&nums[left]>nums[largest]){
            largest =left;
        }
        if(right<heapSize&&nums[right]>nums[largest]){
            largest = right;
        }
        if(largest!=i){
            swap(nums,i,largest);
            maxHeap(nums,largest,heapSize);
        }
    }

    public static void swap(int[] nums,int i,int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
    public static void main(String[] args) {
         int[] nums ={3,2,1,5,6,4};
         int kthLargest = findKthLargest(nums,2);
         System.out.println(kthLargest);
    }
}
