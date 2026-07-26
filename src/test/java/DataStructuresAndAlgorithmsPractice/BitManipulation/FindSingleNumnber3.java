package DataStructuresAndAlgorithmsPractice.BitManipulation;

import java.util.ArrayList;

public class FindSingleNumnber3 {

    //Leet code 260
    public void testSingleNumber() {
        int[] nums = {1, 2, 1, 3, 2, 5};
        System.out.println(singleElement(nums));
    }

    public int[] singleElement(int[] nums) {
        int xor = 0;
        for (int i = 0; i < nums.length; i++) {
            xor = xor ^ nums[i];
        }
        int xorIndex = 1;
        for (int i = 0; i < 32; i++) {
            if ((xor & (1 << i)) != 0) {
                xorIndex = i;
                break;
            }
        }
        int setBit = 0, unSetBit = 0;
        ArrayList<Integer> setGroup = new ArrayList<>();
        ArrayList<Integer> unSetGroup = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if ((nums[i] & (1 << xorIndex)) != 0) {
                setGroup.add(nums[i]);
            } else unSetGroup.add(nums[i]);
        }
        //do xor in both the lists and find the unique
        int group1Xor = 0, group2Xor = 0;
        for (int ele : setGroup)
            group1Xor ^= ele;
        for (int ele : unSetGroup)
            group2Xor ^= ele;

        return new int[] {group1Xor,group2Xor};
    }
}
