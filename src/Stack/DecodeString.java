package Stack;

import java.util.Stack;

public class DecodeString {
    public static String decodeString(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c != ']') {
                stack.push(c);
            } else {
                //1.取出[]内的字符串
                StringBuffer sb = new StringBuffer();
                while (!stack.isEmpty() && Character.isLetter(stack.peek())) {
                    sb.insert(0, stack.pop());
                }
                //获取 [] 之间的字符串
                String sub = sb.toString();
                //去除"["
                stack.pop();
                //2.取出倍数
                sb = new StringBuffer();
                while (!stack.isEmpty() && Character.isDigit(stack.peek())) {
                    sb.insert(0,stack.pop());
                }
                Integer count = Integer.valueOf(sb.toString());
                while (count != 0) {
                    for (char ch : sub.toCharArray()) {
                        stack.push(ch);
                    }
                    count--;
                }
            }
        }
        StringBuffer decode = new StringBuffer();
        while (!stack.isEmpty()) {
            decode.insert(0, stack.pop());
        }
        return decode.toString();
    }

    public static void main(String[] args) {
        String s = "3[a]2[bc]";
        String decodeString = decodeString(s);
        System.out.println(decodeString);
    }
}