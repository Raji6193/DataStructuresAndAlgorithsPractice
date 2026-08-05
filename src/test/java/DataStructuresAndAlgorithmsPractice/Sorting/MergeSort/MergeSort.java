package DataStructuresAndAlgorithmsPractice.Sorting.MergeSort;

import org.junit.Test;

import java.util.Arrays;

public class MergeSort {

    @Test
    public void testMergeSort()
    {
        int nums[] = {18,17,4,1,2,22,11,8};
        System.out.println(Arrays.toString(mergeSort(nums)));
    }

    public int[] mergeSort(int[] nums) {
        sort(nums,0, nums.length-1);
        return nums;
    }

    public void sort(int[] nums, int start, int end) {
        if(start>=end) return; // base case
        int mid = (start+end)/2;
        sort(nums, start,mid); //left recursive call
        sort(nums,mid+1, end); // right recursive call
        mergeTwoArrays(nums, start, mid, end);
    }

    public void mergeTwoArrays(int[] nums, int start, int mid, int end) {
        int p1 = 0, p2 = 0, index = start;
        int[] leftArray = Arrays.copyOfRange(nums, start, mid+1);
        int[] rightArray = Arrays.copyOfRange(nums, mid+1, end+1);

        while(p1<leftArray.length && p2<rightArray.length) {
            if (leftArray[p1] <= rightArray[p2]) {
                nums[index++] = leftArray[p1++];
            } else
                nums[index++] = rightArray[p2++];
        }

        while(p1<leftArray.length)
            nums[index++] = leftArray[p1++];

        while(p2<rightArray.length)
            nums[index++] = rightArray[p2++];
    }
}
