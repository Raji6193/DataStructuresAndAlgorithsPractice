package DataStructuresAndAlgorithmsPractice.Recursion;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PermutationOfNumber {
    @Test
    public void test() {
        int[] nums = {1, 2, 3};
        System.out.println(permutation(nums));
    }

    public List<List<Integer>> permutation(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        permutationHelper(0, nums, list);
        return list;
    }

    public void permutationHelper(int index, int[] nums, List<List<Integer>> list) {
        // base case
        if (index == nums.length) {
            List<Integer> tempList = new ArrayList<>();
            for (int num : nums) {
                tempList.add(num);
            }
            list.add(new ArrayList<>(tempList));
            return;
        }
        // recursive call
        for (int i = index; i < nums.length; i++) {
            swap(index, i, nums);
            permutationHelper(index + 1, nums, list);
            swap(index, i, nums); // backtrack
        }
    }
    
    public void swap(int i, int j, int[] nums) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
