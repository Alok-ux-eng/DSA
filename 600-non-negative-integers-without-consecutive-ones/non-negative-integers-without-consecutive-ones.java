import java.util.*;
class Solution {

    int[][][] dp;
    String s;

    public int solve(int pos, int tight, int prev) {

        // All bits processed
        if (pos == s.length()) {
            return 1;
        }

        if (dp[pos][tight][prev] != -1) {
            return dp[pos][tight][prev];
        }

        int ub = (tight == 1)
                 ? s.charAt(pos) - '0'
                 : 1;

        int ans = 0;

        for (int bit = 0; bit <= ub; bit++) {

            // No consecutive ones
            if (prev == 1 && bit == 1) {
                continue;
            }

            int newTight = (tight == 1 && bit == ub)
                           ? 1 : 0;

            ans += solve(pos + 1, newTight, bit);
        }

        return dp[pos][tight][prev] = ans;
    }

    public int findIntegers(int n) {

        s = Integer.toBinaryString(n);

        int len = s.length();

        dp = new int[len][2][2];

        for (int[][] a : dp) {
            for (int[] b : a) {
                Arrays.fill(b, -1);
            }
        }

        return solve(0, 1, 0);
    }
}
