package DataStructuresAndAlgorithmsPractice.Sorting.MergeSort;

import org.junit.Test;

import java.util.*;

public class TopKFrequentElements {
    @Test
    public void testTopKFrequentElements() {
        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;
        System.out.println(Arrays.toString(topFrequentElememts(nums, k)));
    }

    @Test
    public void testTopKFrequentElements2() {
        int[] nums = {1};
        int k = 1;
        System.out.println(Arrays.toString(topFrequentElememts(nums, k)));
    }

    @Test
    public void testTopKFrequentElements3() {
        int[] nums = {1,2,1,2,1,2,3,1,3,2};
        int k = 2;
        System.out.println(Arrays.toString(topFrequentElememts(nums, k)));
    }

    public int[] topFrequentElememts(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());
        //Sorts in descending order
        //also be written as list.sort((a, b) -> b.getValue() - a.getValue());
        list.sort((a, b) -> Integer.compare(b.getValue(), a.getValue()));

        int[] uniqueNums = new int[k];
        for (int i = 0; i < k; i++) {
            uniqueNums[i] = list.get(i).getKey();
        }
        return uniqueNums;
    }
}
