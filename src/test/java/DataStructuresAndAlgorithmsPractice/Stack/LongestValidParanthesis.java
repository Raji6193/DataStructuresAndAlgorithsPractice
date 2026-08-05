package DataStructuresAndAlgorithmsPractice.Stack;

import org.junit.Test;

import java.util.Stack;

public class LongestValidParanthesis {

    /* leet code  32 TC O(n+m) SC O(n)
    Pseudo Code
            Store indices, not characters.
            Why indices?
            Because we need to calculate the length.
            For every character:
                    If '('
                    Push its index.
                    If ')'
                    Pop one element.
     */
    @Test
    public void testLongestValidParenthesis() {
        String s = ")()())";
        System.out.println(longestValidParanthesis(s));
    }

    @Test
    public void testLongestValidparanthesis2() {
        String s = "(()";
        System.out.println(longestValidParanthesis(s));
    }

    @Test
    public void testLongestValidparanthesis3() {
        String s = "(";
        System.out.println(longestValidParanthesis(s));
    }

    public int longestValidParanthesis(String s) {
        Stack<Integer> stack = new Stack<>();
        int max = 0;
        stack.push(-1);

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ')') {
                stack.pop();
                if (stack.isEmpty())
                    stack.push(i);
                else
                    max = Math.max(max, i - stack.peek());
            } else
                stack.push(i);
        }
        return max;
    }
}
