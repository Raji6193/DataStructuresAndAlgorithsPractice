package DataStructuresAndAlgorithmsPractice.DynamicProgramming;

import org.junit.Test;

import java.util.Arrays;

public class ClimbingStairs {
    //Dynamic Programming - Fibonacci pattern
    //Leet code 70

    @Test
    public void test() {
        int n = 4;
        System.out.println(climbingStairs(n));
        System.out.println(climbStairsDpArray(n));
        System.out.println(climbStairsTabulation(n));
    }

    public int climbingStairs(int n) {
        return helper(n);
    }

    public int helper(int n) {
        if (n == 0 || n == 1)
            return 1;
        return helper(n - 1) + helper(n - 2);
    }

    // top down dp - Memoization
    public int climbStairsDpArray(int n) {
        // dp array to solve the states
        //since its only the n (1 param) its enough to have 1-d array
        //dp[i] -> how many steps need to climb i stairs
        int[] dp = new int[n + 1]; // 4
        Arrays.fill(dp, -1); // {-1,-1,-1,-1} if not done the default array would be {0,0,0,0}
        return helperDpArray(n, dp);
    }

    public int helperDpArray(int n, int[] dp) {
        if (n == 0 || n == 1) return 1;
        // if ans for specific sub problem is computed then simply return
        if (dp[n] != -1) return dp[n];
        int oneStep = helperDpArray(n - 1, dp);
        int twoStep = helperDpArray(n - 2, dp);
        dp[n] = oneStep + twoStep;
        return dp[n];
    }

    // iterative DP - Tabulation

    public int climbStairsTabulation(int n) {
        if (n == 0 || n == 1) return 1;
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        return dp[n];
    }
}

