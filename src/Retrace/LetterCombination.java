package Retrace;

import java.util.ArrayList;
import java.util.List;

public class LetterCombination {
    public static List<String> letterCombinations(String digits) {
        if(digits.length()==0){
            return new ArrayList<String>();
        }
        //1.字符串映射数组
        String[] leR = {"abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        List<String> res = new ArrayList<>();
        String path = "";
        int index=0;
        backtrace(leR,digits,path,index,res);
        return res;
    }
    public static void backtrace(String[] leR,String digits,String path,int index,List<String>res){
        if(path.length()==digits.length()){
            res.add(path);
            return ;
        }
        //1.获取当前循环需要处理的字母
        int digit = digits.charAt(index) - '2';
        String choices = leR[digit];
        for(int i=0;i<choices.length();i++){
            backtrace(leR,digits,path+choices.charAt(i),index+1,res);
//            path+=choices.charAt(i);
//            //2.递归处理下一个位置
//            backtrace(leR,digits,path,index+1,res);
//            //3.达到目标长度
//            path = path.substring(0, path.length() - 1);
        }
    }
    public static void main(String[] args) {
        String digits = "234";
        List<String> strings = letterCombinations(digits);
        System.out.println(strings);
    }
}
