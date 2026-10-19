package binarySearch;

public class SearchInsert {
    public int searchInsert(int[] nums, int target) {
        int l=0,r=nums.length-1;
        int index=-1;
        while(l<r){
            int mid = l + (r-l)/2;
            if(nums[mid]>target){
                r = mid-1;
            } else if (nums[mid]==target) {
                index = mid;
                break;
            }else{
                l=mid+1;
            }
        }
        if(l>=r){
            if(nums[l]<target){ //这里不可以加等于号
                return l+1;
            }else{
                return l;
            }
        }else{
            return index;
        }
    }

    public static void main(String[] args) {
        int[] nums = {1,3,5,6};

        SearchInsert searchInsert = new SearchInsert();
        int insert = searchInsert.searchInsert(nums, 0);
        System.out.println(insert);
    }
}
