package DP;

import java.util.ArrayList;
import java.util.List;

public class generrate {
    public static List<List<Integer>> generate(int numRows) {
        List<Integer> num1 = new ArrayList<>();
        num1.add(1);
        List<List<Integer>> res = new ArrayList<>();
        res.add(num1);
        if(numRows>=2){
            for(int i=2;i<=numRows;i++){
                List<Integer> nums = new ArrayList<>(i);
                List<Integer> prev = res.get(i-2);
                for(int j=0;j<i;j++){
                    if(j==0||j==i-1){
                        nums.add(prev.getFirst());
                    }else{
                        nums.add(prev.get(j-1)+prev.get(j));
                    }

                }
                res.add(nums);
            }
        }

        return res;
    }

    public static void main(String[] args) {
        List<List<Integer>> generate = generate(1);
        System.out.println(generate);
    }
}
