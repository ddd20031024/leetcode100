package MDDP;

public class UniquePaths {
    public static int uniquePaths1(int m,int n){
        //组合数学,有可能超过int表示的最大范围，溢出
        int total = m + n - 2;
        int k = Math.min(m - 1, n - 1);
        long result = 1;

        for (int i = 1; i <= k; i++) {
            result = result * (total - i + 1) / i;
        }

        return (int) result;
    }
    public static int uniquePaths(int m,int n){
        if(m==1||n==1){
            return 1;
        }
        int[][] dp = new int[m][n];
        for(int i=0;i<m;i++){
            dp[i][0]=1;
        }
        for(int j=0;j<n;j++){
            dp[0][j]=1;
        }
        for(int i=1;i<m;i++)
            for(int j=1;j<n;j++){
                dp[i][j] = dp[i-1][j] + dp[i][j-1];
            }
        return dp[m-1][n-1];
    }
    public static void main(String[] args) {
        int uniquePaths = uniquePaths(10, 10);
        System.out.println(uniquePaths);
    }
}
