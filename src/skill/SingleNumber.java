package skill;

import java.util.HashMap;
import java.util.Map;

public class SingleNumber {
    public int singleNumber(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        int singleNum=0;
       for(Map.Entry<Integer,Integer> entry : map.entrySet()){
           if(entry.getValue()==1){
               singleNum =  entry.getKey();
           }
       }
       return singleNum;
    }
    public int singleNumber2(int[] nums) {
        int single = 0;
        for (int num : nums) {
            single ^= num;
        }
        return single;
    }


    public static void main(String[] args) {
        int[] nums = {1,1,2,2,3};
        SingleNumber singleNumber = new SingleNumber();
        int number = singleNumber.singleNumber(nums);
        System.out.println(number);
    }
}
