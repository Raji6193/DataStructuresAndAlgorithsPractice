package DataStructuresAndAlgorithmsPractice.Stack;

import org.junit.Test;

import java.util.Stack;

public class MakeThStringGreat {

    /* leet code  1544 TC O(n) SC O(n)
    Pseudo Code
            Traverse the string from left to right.
            For each character:
                If the stack is empty → push.
                Otherwise compare the current character with the top of the stack.
                If they are the same letter but different cases, pop the stack.
                How to check different cases?
                        ASCII values:
                            'A' = 65
                            'a' = 97
                            Difference = 32
                Otherwise, push the current character.
     */
    @Test
    public void testMakeTheStringGreat() {
        String s = "leEeetcode";
        System.out.println(makeTheStringGreat(s));
    }

    @Test
    public void testMakeTheStringGreat2() {
        String s = "abBAcC";
        System.out.println(makeTheStringGreat(s));
    }

    public String makeTheStringGreat(String s) {
        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {
            if (!stack.isEmpty() && Math.abs(ch - stack.peek()) == 32)
                stack.pop();
            else
                stack.push(ch);
        }

        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.reverse().toString();
    }
}
