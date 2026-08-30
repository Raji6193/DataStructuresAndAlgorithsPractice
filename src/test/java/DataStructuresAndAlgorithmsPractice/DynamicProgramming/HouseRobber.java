package DataStructuresAndAlgorithmsPractice.DynamicProgramming;

import org.junit.Test;

import java.util.Arrays;

public class HouseRobber {
    @Test
    public void test() {
        int[] nums = {1, 2, 3, 1};
        System.out.println(houseRobber(nums));
        System.out.println(houseRobberArray(nums));
        System.out.println(robHousestabulation(nums));
    }

    public int houseRobber(int[] nums) {
        return recurssuion(nums, nums.length);
    }

    public int recurssuion(int[] nums, int n) {
        if (n == 0) return nums[0];
        if (n < 0) return 0;
        //rob
        int rob = nums[n - 1] + recurssuion(nums, n - 2);
        // not rob
        int notRob = recurssuion(nums, n - 1);
        return Math.max(rob, notRob);
    }

    public int houseRobberArray(int[] nums) {
        // create dp array
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return recurssuionArray(nums, nums.length, dp);
    }

    public int recurssuionArray(int[] nums, int n, int[] dp) {
        if (n == 0) return nums[0];
        if (n < 0) return 0;
        if (dp[n-1] != -1) return dp[n];
        //rob
        int rob = nums[n - 1] + recurssuionArray(nums, n - 2, dp);
        // not rob
        int notRob = recurssuionArray(nums, n - 1, dp);
        return Math.max(rob, notRob);
    }

    public int robHousestabulation(int[] nums) {
        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i <= nums.length-1; i++) {
            dp[i] = Math.max(dp[i - 1], nums[i] + dp[i - 2]);
        }
        return dp[nums.length - 1];
    }
}
