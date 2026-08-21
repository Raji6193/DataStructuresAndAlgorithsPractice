package DataStructuresAndAlgorithmsPractice.Recursion;

import org.junit.Test;

public class PrintArray {
    //Fo ay Recursion the time complexity is
    //TC : Unit of work done by one recursive call * the number of calls
    // O(1)*O(n) -> O(n)
    // SC O(1) + O(n) -> this is for call stack

    @Test
    public void test() {
        int[] nums = {1, 2, 3, 4};
        print(0, nums);
    }

    public void print(int index, int[] nums) {
        //base case
        if (index == nums.length)
            return;
        //logic
        System.out.println(nums[index]);
        //recurrence relation
        print(index + 1, nums);
    }
}
