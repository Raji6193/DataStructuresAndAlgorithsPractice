package DataStructuresAndAlgorithmsPractice.Sorting.MergeSort;

import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

public class SubArraySumDivisibleByK {
    @Test
    public void testSubArraySumDivisibleByK() {
        int[] nums = {4, 5, 0, -2, -3, 1};
        int k = 5;
        System.out.println(subArraySumDivisibleByK(nums, k));
        System.out.println(subArraySumDivisibleByKOptimized(nums, k));
    }

    //Bruteforce approach TC: O(n^2) SC: O(1)
    public int subArraySumDivisibleByK(int[] nums, int k) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum % k == 0)
                    count++;
            }
        }
        return count;
    }

    //Optimized approach using prefix sum and hashmap TC: O(n) SC: O(n)
    public int subArraySumDivisibleByKOptimized(int[] nums, int k) {
        int count = 0;
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // Initialize the map with a remainder of 0 and count of 1
        int prefixSum = 0;
        for (int i = 0; i < nums.length; i++) {
            prefixSum += nums[i];
//            int reminder = prefixSum % k;
            int reminder = (prefixSum % k + k) % k; // Handle negative remainders
            count += map.getOrDefault(reminder, 0);
            map.put(reminder, map.getOrDefault(reminder, 0) + 1);
        }
        return count;
    }
}
