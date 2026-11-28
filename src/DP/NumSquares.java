package DP;

import java.util.Arrays;

public class NumSquares {
    //完全背包问题，在总价值不超过n的情况下，要求重量最少，每件物品的重量都为1
    public static int numSquares(int n){
        //1. d[j],凑出j所需的最少数量
        int[] dp = new int[n+1];
        Arrays.fill(dp,n+1);
        dp[0]=0;
        int square=0;
        for(int i=1;i<=Math.sqrt(n);i++){
            square=i*i;
            for(int j=square;j<n+1;j++){
                dp[j]=Math.min(
                        dp[j],
                        dp[j-square]+1
                );
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        int i = numSquares(13);
        System.out.println(i);
    }
}
