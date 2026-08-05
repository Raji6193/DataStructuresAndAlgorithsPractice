package DataStructuresAndAlgorithmsPractice.Stack;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Stack;

public class NextSmallerElement {

    /* Greeks for Greeks TC O(n) SC O(n)
    Pseudo Code
        Traverse the array from right to left.
        The stack stores possible candidates for the next smaller element.
        Before processing the current element:
            Remove all elements that are greater than or equal to the current element.
            The top of the stack (if any) is the next smaller element.
            Push the current element onto the stack.
     */

    @Test
    public void testNextSmallerElement() {
        int[] arr = {4, 8, 5, 2, 25};
        System.out.println(nextSmallerNumber(arr));
    }

    public ArrayList<Integer> nextSmallerNumber(int[] arr) {
        Stack<Integer> stack = new Stack<>();

        int[] output = new int[arr.length];
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = arr.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() >= arr[i]) {
                stack.pop();
            }

            if (stack.isEmpty())
                output[i] = -1;
            else
                output[i] = stack.peek();
            stack.push(arr[i]);
        }

        for (int i = 0; i<output.length; i++)
            list.add(output[i]);
        return list;
    }
}
