package binarySearch;

import java.sql.SQLOutput;
import java.util.Scanner;

public class FindMidlle {
    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
         if(nums1.length > nums2.length){
             return findMedianSortedArrays(nums2,nums1);
         }
         int m = nums1.length;
         int n = nums2.length;

         int  low =0;
         int high =m;
         double midNum=0;
         while(low<=high){
             int i = low+(high-low)/2;
             int j = (m+n+1)/2 - i;

             int left1 = (i==0)?Integer.MIN_VALUE:nums1[i-1];
             int right1 = (i==m)?Integer.MAX_VALUE:nums1[i];
             int left2 = (j==0)?Integer.MIN_VALUE:nums2[j-1];
             int right2 = (j==n)?Integer.MAX_VALUE:nums2[j];

             if(left1<=right2&&right1>=left2){
                 if((m+n)%2==0){
                     midNum = (double) (Math.max(left1,left2)+Math.min(right1,right2))/2;

                 }else{
                     midNum = Math.max(left1,left2);
                 }
                 break;
             }else if(left1>right2){
                 high=i-1;
             }else if(right1<left2){
                 low=i+1;
             }
         }

         return midNum;
    }

    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("输入第一个数组的长度:");
//        int m = sc.nextInt();
//        int[] nums1 = new int[m];
//        System.out.println("输入第一个数组:");
//        for(int i=0;i<m;i++){
//            sc.nextInt();
//        }
//        System.out.println("输入第二个数组的长度:");
//        int n = sc.nextInt();
//        System.out.println("输入第二个数组");
//        int[] nums2 = new int[n];
//        for(int i=0;i<n;i++){
//            sc.nextInt();
//        }
        int []nums1 = {1,2};
        int []nums2 = {2,3,4};
        double medianSortedArrays = findMedianSortedArrays(nums1, nums2);
        System.out.println(medianSortedArrays);
    }
}
