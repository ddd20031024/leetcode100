package DP;

public class ClimbStairs {
    public static int climbStairs(int n) {
        int[] fn = new int[45];
        fn[0]=1;
        fn[1]=2;
        if(n>2){
            for(int i=2;i<n;i++){
                fn[i] = fn[i-1] +fn[i-2];
            }
        }
        return fn[n-1];
    }

    public static void main(String[] args) {
        int i = climbStairs(1);
        System.out.println(i);
    }
}
