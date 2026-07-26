package DataStructuresAndAlgorithmsPractice.Sorting.CountSort;

import org.junit.Test;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;

public class CountSort {

    @Test
    public void tetsCountSort() {
        int[] nums = {5,1,4,3,2};
        System.out.println(Arrays.toString(countSort(nums)));
    }

    public int[] countSort(int[] nums) {
        int max= Integer.MIN_VALUE;
        for(int i=0; i<nums.length;i++){
            max = Math.max(max,nums[i]);
        }

        int[] freq = new int[max+1];
        //initialize the numbers
        for(int i=0;i<nums.length;i++){
            freq[nums[i]]++;
        }

        int index=0;
        for(int i=0;i<freq.length;i++){
            for(int j = 0; j<freq[i];j++) {
                nums[index++] = i;
            }
        }
        return nums;
    }
}
