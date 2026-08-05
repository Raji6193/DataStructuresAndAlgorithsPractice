package DataStructuresAndAlgorithmsPractice.Stack;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class PreviousSmallerElement {

    @Test
    public void test() {
        int[] nums = {1, 6, 2};
        System.out.println(previousSmallerElement(nums));
    }

    @Test
    public void test1() {
        int[] nums = {1, 5, 0, 3, 4, 5};
        System.out.println(previousSmallerElement(nums));
    }

    @Test
    public void test2() {
        int[] nums = {1, 5, 0, 3, 2, 4};
        System.out.println(previousSmallerElement(nums));
    }

    @Test
    public void test3() {
        int[] nums = {8, 8, 2, 2, 4, 9, 1, 1, 5, 10};
        System.out.println(previousSmallerElement(nums));
    }

    public ArrayList<Integer> previousSmallerElement(int[] nums) {
        int[] output = new int[nums.length];
        output[0] = -1;
        ArrayList<Integer> list = new ArrayList<>();

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < nums.length; i++) {
            while (!stack.isEmpty() && nums[i] <= stack.peek()) {
                stack.pop();
                if (stack.isEmpty())
                    output[i] = -1;
            }

            if (!stack.isEmpty() && nums[i] > stack.peek()) {
                output[i] = stack.peek();
            }
            stack.push(nums[i]);
        }
        for (int i : output) {
            list.add(i);
        }
        return list;
    }
}
