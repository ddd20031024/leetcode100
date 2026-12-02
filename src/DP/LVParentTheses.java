package DP;

import java.util.ArrayDeque;

public class LVParentTheses {
//    public static int longestValidParentheses(String s) {
//        ArrayDeque<Character> stack = new ArrayDeque<Character>();
//        int num=0;
//        for(int i=0;i<s.length();i++){
//           if(!stack.isEmpty()&&stack.peek()=='('&&s.charAt(i)==')'){
//               stack.pop();
//               num+=2;
//               continue;
//           }
//           stack.push(s.charAt(i));
//        }
//        return num;
//    }
    public static int longestValidParentheses(String s) {
        ArrayDeque<Integer> stack = new ArrayDeque<Integer>();
        stack.push(-1);
        int maxLen=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                stack.push(i);
            }else{
                stack.pop();
                if(stack.isEmpty()){
                    //让新的右括号下标成为边界
                    stack.push(i);
                }else{
                    maxLen = Math.max(maxLen,i-stack.peek());
                }
            }
        }
        return maxLen;
    }
    public static void main(String[] args) {
        String s = "()(()";
        int i = longestValidParentheses(s);
        System.out.println(i);
    }
}
