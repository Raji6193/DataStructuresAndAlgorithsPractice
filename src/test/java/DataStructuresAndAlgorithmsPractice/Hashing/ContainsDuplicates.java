package DataStructuresAndAlgorithmsPractice.Hashing;

import org.junit.Test;

import java.util.*;

public class ContainsDuplicates {
    @Test
    public void testContainsDuplicates() {
        int[] nums = {1, 2, 3, 1};
        System.out.println(containsDuplicates(nums));
    }

    @Test
    public void testContainsDuplicates2() {
        int[] nums = {1, 2, 3, 4};
        System.out.println(containsDuplicates(nums));
    }

    @Test
    public void testContainsDuplicates3() {
        int[] nums = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};
        System.out.println(containsDuplicates(nums));
    }
    //TC O(n) SC O(n) leet code 217
    public boolean containsDuplicates(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
            if(map.get(nums[i])>1)
                return true;
        }
        return false;
    }
}
