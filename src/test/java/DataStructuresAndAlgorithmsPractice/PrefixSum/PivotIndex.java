package DataStructuresAndAlgorithmsPractice.PrefixSum;

import org.junit.Test;

public class PivotIndex {
    //LeetCode 724
    //TC O(n)
    //SC O(1)
    @Test
    public void testPivotIndex() {
        int[] nums = {1, 7, 3, 6, 5, 6};
        System.out.println(pivotIndex(nums));
    }

    @Test
    public void testPivotIndex2() {
        int[] nums = {1, 2, 3};
        System.out.println(pivotIndex(nums));
    }

    @Test
    public void testPivotIndex3() {
        int[] nums = {2, 1, -1};
        System.out.println(pivotIndex(nums));
    }

    public int pivotIndex(int[] nums) {
        int totalSum = 0, leftSum = 0, rightSum = 0;

        for (int i = 0; i < nums.length; i++) {
            totalSum += nums[i];
        }
        for (int i = 0; i < nums.length; i++) {
            rightSum = totalSum - leftSum - nums[i];
            if (leftSum == rightSum)
                return i;
            leftSum += nums[i];
        }
        return -1;
    }
}
