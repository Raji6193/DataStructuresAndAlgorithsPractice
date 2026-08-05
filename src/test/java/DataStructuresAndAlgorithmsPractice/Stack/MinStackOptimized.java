package DataStructuresAndAlgorithmsPractice.Stack;

import java.util.EmptyStackException;
import java.util.Stack;

public class MinStackOptimized {
    public Stack<Integer> stack;
    int min;

    public MinStackOptimized() {
        stack = new Stack<>();
        min = Integer.MAX_VALUE;
    }

    public void push(int ele) {
        if (stack.isEmpty()) {
            min = ele;
            stack.push(ele);
        } else if (ele < min) {
            int encodedEle = 2 * ele - min;
            min = ele;
            stack.push(encodedEle);
        } else stack.push(ele);
    }

    public int pop() {
        if (stack.isEmpty()) throw new EmptyStackException();
        Integer pop = stack.pop();
        int originalValue = 0;
        if (pop > 0) return pop;
        // pop could be original value or encoded value
        // pop is original when the value is greater than the min at the time of insertion
        // pop is encoded value when the value is less than the min, at the time of insertion
        if (pop < min) {
            originalValue = min;
            min = 2 * min - pop;
        }
        return originalValue;
    }

    public int top() {
        if (stack.isEmpty()) throw new EmptyStackException();
        Integer peek = stack.peek();
        if (peek > min) return peek;
        else return min;
    }

    public int getMin() {
        return min;
    }

    public static void main(String[] args) {
        MinStackOptimized minStack = new MinStackOptimized();
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        System.out.println(minStack.getMin()); // return -3
        minStack.pop();
        System.out.println(minStack.top());    // return 0
        System.out.println(minStack.getMin());
    }
}
