package binarySearch;

public class Search {
    public int search(int[] nums,int target){
        //判断哪边有序即可
        int right = nums.length-1;
        int left =0;
        int ans=-1;
        while(left<=right){
          int mid =left + (right -left)/2;
          if (nums[mid] == target){
              return mid;
          }
          if(nums[left]<=nums[mid]){
              //左边有序
              if(nums[left]<=target&&target<nums[mid]){
                  right=mid-1;
              }else{
                  left = mid+1;
              }
          }else{
              //右边有序
              if(target<=nums[right]&&target>nums[mid]){
                  left=mid+1;
              }else{
                  right = mid-1;
              }
          }
        }
        return ans;
    }

    public static void main(String[] args) {
       int [] nums ={4,5,6,7,0,1,2};
       Search search = new Search();
       int searched = search.search(nums, 8);
        System.out.println(searched);
    }
}
