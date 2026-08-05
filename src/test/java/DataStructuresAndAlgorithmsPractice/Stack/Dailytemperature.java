//package DataStructuresAndAlgorithmsPractice.Stack;
//
//import org.junit.Test;
//
//import java.util.Stack;
//
//public class Dailytemperature {
//    @Test
//    public void test() {
//        int[] temperatures = {73,74,75,71,69,72,76,73};
//        System.out.println(dailyTemperature(temperatures));
//    }
//
//    public int[] dailyTemperature(int[] temperatures) {
//        int[] output = new int[temperatures.length];
//        Stack<Integer> stack = new Stack<>();
//
//        for (int i = 0; i < temperatures.length; i++) {
//            if(!stack.isEmpty() && temperatures[i]>temperatures[stack.peek()]){
//                output[stack.peek()] =  i-stack.pop();
//            }
//
//        }
//    }
//}
