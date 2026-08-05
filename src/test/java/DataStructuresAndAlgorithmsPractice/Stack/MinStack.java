package DataStructuresAndAlgorithmsPractice.Stack;

import java.util.Map;
import java.util.Stack;

public class MinStack {
    class SimpleEntry {
        int min;
        int value;

        public SimpleEntry(int value, int min) {
            this.min = min;
            this.value = value;
        }
    }

    Stack<SimpleEntry> stack;
    int min;

    public MinStack() {
        stack = new Stack<>();
        min = Integer.MAX_VALUE;
    }

    public void push(int ele) {
        int min = stack.isEmpty() ? ele : Math.min(ele , stack.peek().min);
        stack.push(new SimpleEntry(ele, min));

    }

    public void pop() {
        stack.pop();
    }

    public int top() {
        return stack.peek().value;
    }

    public int getMin() {
        return stack.peek().min;
    }

    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        System.out.println(minStack.getMin()); // return -3
        minStack.pop();
        System.out.println(minStack.top());    // return 0
        System.out.println(minStack.getMin()); // return -2
    }
}
