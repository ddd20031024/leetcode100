package array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Merge {
    public int[][] merge(int[][] intervals) {
        if(intervals.length==0){
            return null;
        }
        List<int[]> merge = new ArrayList<>();
        Arrays.sort(intervals, new Comparator<int[]>() {
            @Override
            public int compare(int[] o1, int[] o2) {
                return Integer.compare(o1[0],o2[0]);
            }
        });
        for(int i=0;i<intervals.length;i++){
            int l = intervals[i][0],r=intervals[i][1];
            if(merge.isEmpty() || merge.getLast()[1] < l){
                merge.add(new int[]{l,r});
            }else{
                merge.getLast()[1] = Math.max(merge.getLast()[1],r);
            }
        }
        return merge.toArray(new int[merge.size()][]);
    }

    public static void main(String[] args) {

    }
}
