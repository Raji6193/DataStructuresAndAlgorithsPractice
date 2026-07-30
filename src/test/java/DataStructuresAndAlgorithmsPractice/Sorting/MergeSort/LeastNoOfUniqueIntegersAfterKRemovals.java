package DataStructuresAndAlgorithmsPractice.Sorting.MergeSort;

import org.junit.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LeastNoOfUniqueIntegersAfterKRemovals {

    @Test
    public void testLeastNoOfUniqueIntegers() {
        int[] nums = {5, 5, 4};
        int k = 1;
        System.out.println(leastNoOfUniqueIntegersAfterKRemovals(nums, k));
    }

    @Test
    public void testLeastNoOfUniqueIntegers2() {
        int[] nums = {4, 3, 1, 1, 3, 3, 2};
        int k = 3;
        System.out.println(leastNoOfUniqueIntegersAfterKRemovals(nums, k));
    }

    @Test
    public void testLeastNoOfUniqueIntegers3() {
        int[] nums = {2, 1, 1, 3, 3, 3};
        int k = 3;
        System.out.println(leastNoOfUniqueIntegersAfterKRemovals(nums, k));
    }

    @Test
    public void testLeastNoOfUniqueIntegers4() {
        int[] nums = {9, 17, 11, 19, 4, 22, 27, 15, 24, 30, 45, 11, 17, 37, 37};
        int k = 8;
        System.out.println(leastNoOfUniqueIntegersAfterKRemovals(nums, k));
    }

    public int leastNoOfUniqueIntegersAfterKRemovals(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        int count = k;

        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());
        list.sort((a, b) -> Integer.compare(a.getValue(), b.getValue()));

        for (int i = 0; i < list.size(); i++) {
            int frequency = list.get(i).getValue();

            if (count >= frequency) {
                count = count - frequency;
                list.remove(i);
                i--;
            } else
                break;
        }
        return list.size();
    }
}
