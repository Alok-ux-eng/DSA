class Solution {

    public int solve(int i, boolean tight, int countOne, String s, int[][][] dp) {
        if(i == s.length()) {
            return countOne;
        }
        if(tight == true) {
            if(dp[i][1][countOne] != -1) {
                return dp[i][1][countOne];
            }
        }else{
            if(dp[i][0][countOne] != -1) {
                return dp[i][0][countOne];
            }
        }
        int lb = 0;
        int ub;
        if(tight == true) {
            ub = s.charAt(i) - '0';
        }else{
            ub = 9;
        }
        int ans = 0;
        for(int digit = lb; digit <= ub; digit++) {
            boolean newTight = tight && (digit == ub);
            int newCount = countOne;
            if(digit == 1) {
                newCount++;
            }
            ans += solve(i + 1, newTight, newCount, s, dp);
        }
        if(tight == true) {
            return dp[i][1][countOne] = ans;
        }else{
            return dp[i][0][countOne] = ans;
        }
    }
    public int countDigitOne(int n) {
        String s = String.valueOf(n);
        int[][][] dp = new int[s.length()][2][s.length() + 1];
        for(int i = 0; i < s.length(); i++) {
            for(int j = 0; j < 2; j++) {
                Arrays.fill(dp[i][j], -1);
            }
        }
        return solve(0, true, 0, s, dp);
    }
}