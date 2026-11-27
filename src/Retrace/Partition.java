package Retrace;

import java.util.ArrayList;
import java.util.List;

public class Partition {
    public static List<List<String>> partition(String s) {
        List<String> path = new ArrayList<>();
        List<List<String>> res = new ArrayList<>();
        int start=0;
        backtrace(start,s,path,res);
        return res;
    }
    public static void backtrace(int start,String s,List<String>path,List<List<String>>res){
        if(start==s.length()){
            res.add(new ArrayList<>(path));
        }
        for(int end=start;end<s.length();end++){
            if(!is_hw(s,start,end)){
                continue;
            }
            path.add(s.substring(start,end+1));
            backtrace(end+1,s,path,res);
            path.removeLast();
        }
    }
    public static boolean is_hw(String s,int left,int right){
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static void main(String[] args) {
       String s="aab";
        List<List<String>> partition = partition(s);
        System.out.println(partition);
    }
}
