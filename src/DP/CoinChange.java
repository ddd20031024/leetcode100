package DP;

import java.util.Arrays;
import java.util.Map;

public class CoinChange {
    public static int coinChange(int[] coins,int amount){
        int[] dp = new int[amount+1];
        Arrays.fill(dp,amount);
        dp[0] = 0;
        for(int i=0;i<coins.length;i++){
            for(int j=coins[i];j<=amount;j++){
                dp[j] = Math.min(dp[j],dp[j-coins[i]]+1);
            }
        }
        if(dp[amount]==amount+1){
            return -1;
        }
        return dp[amount];
    }

    public static void main(String[] args) {

    }
}
