package Heap;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class TopKFrequent {
    public static int[] topKFrequent(int[] nums, int k) {
        int[] ans = new int[k];
       Map<Integer,Integer> m = new HashMap<>();
       for(int num:nums){
           m.put(num,m.getOrDefault(num,0)+1);
       }
        PriorityQueue<Map.Entry<Integer,Integer>> heap = new PriorityQueue<>(
                (a,b)-> Integer.compare(a.getValue(),b.getValue())
        );
       for(Map.Entry<Integer,Integer> entry: m.entrySet()){
           heap.offer(entry);
           if(heap.size()>k){
               heap.poll();
           }
       }
       for(int i=0;i<k;i++){
           ans[i] = heap.peek().getKey();
           heap.poll();
       }
//       for(int i=0;i<k;i++){
//           int maxValue=0;
//           int maxKey=0;
//           for(Map.Entry<Integer,Integer> entry:m.entrySet()){
//               if(entry.getValue()>maxValue){
//                   maxValue=entry.getValue();
//                   maxKey = entry.getKey();
//               }
//           }
//           m.put(maxKey,0);
//           ans[i] = maxKey;
//       }
       return ans;
    }
    public static void main(String[] args) {
        int[] nums = {1,2,1,2,1,2,3,1,3,2};
        int[] topKFrequent = topKFrequent(nums,2);
        System.out.println(Arrays.toString(topKFrequent));
    }
}
