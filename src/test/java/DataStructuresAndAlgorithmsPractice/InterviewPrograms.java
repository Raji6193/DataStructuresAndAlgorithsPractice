package DataStructuresAndAlgorithmsPractice;

import org.junit.Test;

import java.util.Stack;

public class InterviewPrograms {

    @Test //TC O(n^2) SC O(n)
    public void removeAdjacentDuplicates() {
        String s = "Aaabcffcde";
        System.out.println(removeAdjacentCharacter(s));
    }

    @Test //TC O(n) SC O(n)
    public void removeAdjacentDuplicates2() {
        String s = "Aaabcffcde";
        System.out.println(removeAdjacentCharacterWithStack(s));
    }

    //TC O(n^2)
    public String removeAdjacentCharacter(String s) {
        int left = 0, right = 0;

        if (s == null || s.length() < 2)
            return s;

        String newStr = s;

        while (true) {
            String updatedStr = removeDuplicates(newStr.toCharArray());
            if (updatedStr.equals(newStr)) {
                break;
            }
            newStr = updatedStr;
        }

        return newStr;
    }

    public String removeDuplicates(char[] ch) {
        for (int i = 0; i < ch.length - 1; i++) {
            if (ch[i] == ch[i + 1]) {
                ch[i] = ' ';
                ch[i + 1] = ' ';
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ch.length; i++) {
            if (ch[i] != ' ')
                sb.append(ch[i]);
        }
        return sb.toString();
    }

    //Optimized with Stack TC  O(n)


    public String removeAdjacentCharacterWithStack(String s) {

        if (s == null || s.length() < 2)
            return s;

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char current = s.charAt(i);

            if (!stack.isEmpty() && stack.peek() == current) {

                // Remove adjacent duplicate
                stack.pop();

            } else {

                // Add character to stack
                stack.push(current);
            }
        }

        StringBuilder result = new StringBuilder();

        for (char ch : stack) {
            result.append(ch);
        }

        return result.toString();
    }
}
