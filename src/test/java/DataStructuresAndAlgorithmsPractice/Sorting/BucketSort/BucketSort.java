package DataStructuresAndAlgorithmsPractice.Sorting.BucketSort;

import org.junit.Test;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class BucketSort {

    //O(nlogn)
    //Iterative sort
    @Test
    public void testBucketSort() {
        int[] nums = {5, 1, 4, 3, 2};
        System.out.println(Arrays.toString(bucketSort(nums)));
    }

    public int[] bucketSort(int[] nums) {
        //find min and max -> to define the range of elements in the array

        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
            min = Math.min(min, nums[i]);
        }

        //No of buckets required
        int noOfBuckets = nums.length;
        //Compute the capacity of the bucket
        int capacity = (max - min) / nums.length + 1;

        //inside the bucket, create list to hold the values
        ArrayList<Integer>[] list = new ArrayList[noOfBuckets];

        //Iterate the buckets, initialise them with empty lists, so that they can store elements
        for (int i = 0; i < noOfBuckets; i++) {
            list[i] = new ArrayList<>();
        }

        //Iterate the input array, find the bucket index store the elements
        for (int i = 0; i < nums.length; i++) {
            int bucketIndex = (nums[i] - min) / capacity;
            list[bucketIndex].add(nums[i]);
        }
        int index = 0;
        //sort all the list internally and then form the output
        for (int i = 0; i < noOfBuckets; i++) {
            Collections.sort(list[i]);
            for (int j = 0; j < list[i].size(); j++) {
                nums[index++] = list[i].get(j);
            }
        }
        return nums;
    }
}
