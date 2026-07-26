package DataStructuresAndAlgorithmsPractice.Sorting.SelectionSort;

import org.junit.Test;

import java.util.Arrays;

public class SelectionSort {

    @Test
    public void test() {
        int[] nums = {5, 1, 3, 2, 4};
        System.out.println(Arrays.toString(selectionSort(nums)));
    }

    public int[] selectionSort(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int minIndex = i;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[minIndex] > nums[j]) {
                    minIndex = j;
                }
            }

            int temp = nums[minIndex];
            nums[minIndex] = nums[i];
            nums[i] = temp;
        }
        return nums;
    }
}
