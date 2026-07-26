package DataStructuresAndAlgorithmsPractice.Sorting.BubbleSort;

import org.junit.Test;

import java.util.Arrays;

public class BubbleSort {

    @Test
    public void test() {
        int[] nums = {5, 1, 4, 3, 2};
        System.out.println(Arrays.toString(bubbleSort(nums)));
    }

    public int[] bubbleSort(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            boolean swap =false;
            for (int j = 0; j < nums.length - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                    swap = true;
                }
            }
            if (!swap)
                break;
        }
        return nums;
    }
}
