package DataStructuresAndAlgorithmsPractice.Stack;

import org.junit.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Stack;

public class NextGreaterElement {

    /* leet code  496 TC O(n+m) SC O(n)
    Pseudo Code
        Instead of searching repeatedly,
        First compute the next greater element for every element in nums2.
        Store the answers in a HashMap.
        Then simply look up every number from nums1.
     */
    @Test
    public void testNextGreaterElement() {
        int[] nums1 = {4, 1, 2};
        int[] nums2 = {1, 3, 4, 2};
        System.out.println(Arrays.toString(nextGreaterElement(nums1, nums2)));
    }

    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> stack = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] output = new int[nums1.length];

        for (int i = nums2.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= nums2[i]) {
                stack.pop();
            }
            if (!stack.isEmpty() && stack.peek() > nums2[i]) {
                map.put(nums2[i], stack.peek());
            } else map.put(nums2[i], -1);

            stack.push(nums2[i]);
        }

        for (int i=0;i<nums1.length;i++){
            output[i] = map.get(nums1[i]);
        }

        return output;
    }
}
