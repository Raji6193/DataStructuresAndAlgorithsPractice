package DataStructuresAndAlgorithmsPractice.DynamicProgramming;

import org.junit.Test;

public class LongestCommonSubString {

    // Dynamic Programming - Least Common Subsequence

    @Test
    public void test() {
        String s1 = "abcde";
        String s2 = "abc";
        System.out.println(longestCommonSubstring(s1, s2));
    }

    public int longestCommonSubstring(String s1, String s2) {
        int[][] dp = new int[s1.length() + 1][s2.length() + 1];
        int ans = 0;
        for (int i = 1; i <= s1.length(); i++) {
            for (int j = 1; j <= s2.length(); j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                    ans = Math.max(ans, dp[i][j]);
                } else dp[i][j] = 0;
            }
        }
        return ans;
    }
}