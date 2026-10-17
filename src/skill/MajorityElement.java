package skill;

import java.util.HashMap;
import java.util.Map;

public class MajorityElement {
    public int majorityElement(int[] nums){
        Map<Integer,Integer> map = new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int majElement=0;
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            if(entry.getValue()>=Math.ceil((double)nums.length/2)){
                   majElement = entry.getKey();
            }
        }
        return majElement;
    }

    public static void main(String[] args) {
        int[] nums = {1,1,1,1,2,3,3};
        MajorityElement majorityElement = new MajorityElement();
        int element = majorityElement.majorityElement(nums);
        System.out.println(element);
    }
}
