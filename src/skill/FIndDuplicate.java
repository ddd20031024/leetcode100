package skill;

import SlidingWindow.FindAnagrams;

import java.util.Arrays;

public class FIndDuplicate {
    public int findDuplicate(int[] nums) {
        int n = nums.length;
        int l = 1, r = n - 1, ans = -1;
        while (l <= r) {
            int mid = (l + r) >> 1;
            int cnt = 0;
            for (int i = 0; i < n; ++i) {
                if (nums[i] <= mid) {
                    cnt++;
                }
            }
            if (cnt <= mid) {
                l = mid + 1;
            } else {
                r = mid - 1;
                ans = mid;
            }
        }
        return ans;
    }


    public static void main(String[] args) {
        int[] nums = {3,2,1,4,2};
        FIndDuplicate fIndDuplicate = new FIndDuplicate();
        int duplicate = fIndDuplicate.findDuplicate(nums);
        System.out.println(duplicate);
    }
}
