package MDDP;

public class LongestPalindrome {
    public static String longestPalindrome(String s) {
        if(s.length()<2){
            return s;
        }
        boolean dp[][] = new boolean[s.length()][s.length()];
        int start =0;
        int maxLen=1;
        for(int i=s.length()-1;i>=0;i--){
            dp[i][i] = true;
            for(int j=i+1;j<s.length();j++){
                if(s.charAt(j)==s.charAt(i)){
                    dp[i][j] = (j-i<=2) || dp[i+1][j-1];
                }
                if(dp[i][j]&&j+1-i>maxLen){
                    start=i;
                    maxLen=j+1-i;
                }
            }
        }
        return s.substring(start,start+maxLen);
    }

    public static void main(String[] args) {
        String s = "aaaa";
        String s1 = longestPalindrome(s);
        System.out.println(s1);
    }
}
