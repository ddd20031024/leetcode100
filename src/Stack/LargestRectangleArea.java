package Stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class LargestRectangleArea {
    public static int largestRectangleArea(int[] heights) {
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea=0;
        for(int i=0;i<=heights.length;i++){
            int currentHeight = (i==heights.length)?0:heights[i];
            while(!stack.isEmpty()&&heights[stack.peek()]>currentHeight){
                int index = stack.pop();
                //栈为空，说明左边不存在更矮的柱子
                int left = (stack.isEmpty())?-1:stack.peek();
                int width =i - left -1;
                //新的栈顶保存的是比当前弹出去元素小的下标
                maxArea = Math.max(maxArea,width*heights[index]);

            }
            if(i<heights.length){
                stack.push(i);
            }

        }

        return maxArea;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  =sc.nextInt();
        int[] heights = new int[n];
        for(int i=0;i<n;i++){
            heights[i] = sc.nextInt();
        }
        int area = largestRectangleArea(heights);
        System.out.println(area);
    }
}
