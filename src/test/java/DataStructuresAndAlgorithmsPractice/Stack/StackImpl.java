package DataStructuresAndAlgorithmsPractice.Stack;


interface stackInf {

    // After java 9 we can have the implementation in the interface itself with a static method
    // create an abstract class to get rid of overriding all the methods of an interface
    public void push(int val);

    public int pop();

    public int peek();

    public boolean isEmpty();

    public int getSize();
}

public class StackImpl implements stackInf {

    int[] arr;
    int size;
    int top; //pointer to access elements at top of the stack

    public StackImpl(int size) {
        this.size = size;
        this.top = -1;
        this.arr = new int[size];
    }

    //Insert element at th top of the stack
    public void push(int val) {
        if (top > size - 1) {
            System.out.println("Stack is full, no iteration possible");
        }
        arr[++top] = val;
    }

    //Returns the element at he top of th stack and remove it
    public int pop() {
        if (top < 0) {
            System.out.println("Stack is empty so returning the default value");
            return Integer.MIN_VALUE;
        }
        int pop = arr[top];
        arr[top] = 0;
        top--;
        return pop;
    }

    //Returns the elment at the top of the stack dont remove it
    public int peek() {
        if (top < 0) {
            System.out.println("Stack is empty so returning the default value");
            return Integer.MIN_VALUE;
        }
        return arr[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int getSize() {
        return top;
    }

    public static void main(String[] args) {
        stackInf stack = new StackImpl(10);
        System.out.println(stack.isEmpty());
        stack.push(5);
        stack.push(34);
        stack.push(4);
        stack.push(1);
        System.out.println(stack.getSize());
        stack.pop();
        System.out.println(stack.peek());
    }
}