package Retrace;

import java.util.ArrayList;
import java.util.List;

public class GenerateParenthesis {
    public static List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        String path = "";
        int left=0; //左括号的使用个数
        int right=0; //右括号的使用个数
        backtrace(n,res,left,right,path);
        return res;
    }
    public static void backtrace(int n,List<String> res,int left,int right,String path){
        if(left==n&&right==n){
            res.add(path);
            return;
        }
        if(left<n){
            backtrace(n,res,left+1,right,path+"(");
        }
        if(right<left){
            backtrace(n,res,left,right+1,path+")");
        }

    }
    public static void main(String[] args) {
        List<String> strings = generateParenthesis(3);
        System.out.println(strings);
    }
}
