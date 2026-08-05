package DataStructuresAndAlgorithmsPractice.Stack;

import org.junit.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class ValidParanthesis {

    // leetcode 20
    //TC O(n) SC O(n)
    @Test
    public void testValidParanthesis() {
        String s = "()";
        System.out.println(isValidParanthesis(s));
    }

    @Test
    public void testValidParanthesis1() {
        String s = "([)]";
        System.out.println(isValidParanthesis(s));
    }

    public boolean isValidParanthesis(String s) {
        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put('}', '{');
        map.put(']', '[');

        Stack<Character> stack = new Stack<>();

        if (s.length() % 2 != 0) return false;

        for (char ch : s.toCharArray()) {
            if (!stack.isEmpty() && map.containsKey(ch) && map.get(ch) == stack.peek())
                stack.pop();
            else stack.push(ch);
        }
        return stack.isEmpty();
    }
}
