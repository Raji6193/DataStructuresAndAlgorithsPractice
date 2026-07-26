package DataStructuresAndAlgorithmsPractice.BitManipulation;

import org.junit.Test;

public class FindSingleElement2 {

    //LeetCode 137
    @Test
    public void testSingleNumber() {
        int[] nums = {2, 2, 3, 2};
        System.out.println(singleNumber(nums));
    }

    public int singleNumber(int[] nums) {
        int ans = 0;
        for (int i = 0; i < 32; i++) {
            int count = 0;
            for (int j = 0; j < nums.length; j++) {
                //2&(1&0) 2&(1<<1)  2&(1<<2)
                boolean isSet = (nums[j] & (1 << i)) != 0;
                if (isSet) count++;
            } //3 & (1<<0) => 011A
            if (count % 3 != 0)
                ans = ans | (1 << i);
        }
        return ans;
    }
}