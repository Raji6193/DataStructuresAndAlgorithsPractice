package DataStructuresAndAlgorithmsPractice.Queue;

import org.junit.Test;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.LinkedList;

public class GenerateFirstKNumbersFromTheArray {

    //TC O(n*k)

    @Test
    public void test() {
        int[] nums = {2, 5, 6};
        int k = 20;
        System.out.println(Arrays.toString(findNumbers(nums, k)));
    }

    public int[] findNumbers(int[] nums, int k) {
//        Queue<Integer> queue = new LinkedList<>();
        ArrayDeque<Integer> queue = new ArrayDeque<>();

        int count = 0;
        queue.offer(0);
        int[] ans = new int[k];

        while (count < k) {
            int root = queue.pop();
            for (int i = 0; i < nums.length; i++) {
                if (count >= k) break;
                int number = root * 10 + nums[i];
                ans[count++] = number;
                queue.offer(number);
            }
        }
        return ans;
    }
}
