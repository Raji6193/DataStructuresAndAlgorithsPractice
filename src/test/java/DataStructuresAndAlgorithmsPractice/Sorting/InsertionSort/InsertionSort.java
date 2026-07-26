package DataStructuresAndAlgorithmsPractice.Sorting.InsertionSort;

import org.junit.Test;

import java.util.Arrays;

public class InsertionSort {

    @Test
    public void testInsertionSort() {
        int[] nums = {5,1,4,3,2};
        System.out.println(Arrays.toString(insertionSort(nums)));
    }

    public int[] insertionSort(int[] nums) {
        for(int i=0; i<nums.length; i++) {
            for (int  j=i; j>0;j--) {
                if(nums[j] <nums[j-1]) {
                    int temp = nums[j];
                    nums[j] = nums[j-1];
                    nums[j-1] = temp;
                }
            }
        }
        return nums;
    }
}
