package DataStructuresAndAlgorithmsPractice.Stack;

import org.junit.Test;

import java.util.Arrays;
import java.util.Stack;

public class Dailytemperature {
    @Test
    public void test() {
        int[] temperatures = {73,74,75,71,69,72,76,73};
        System.out.println(Arrays.toString(dailyTemperature(temperatures)));
    }

    public int[] dailyTemperature(int[] temperatures) {
        int[] output = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < temperatures.length; i++) {
            while(!stack.isEmpty() && temperatures[i]>temperatures[stack.peek()]){
                int day = stack.peek();
                output[day] =  i-stack.pop();
            }
            stack.push(i);
        }
        return output;
    }
}
