package DataStructuresAndAlgorithmsPractice.Stack;

import org.junit.Test;

import java.util.Stack;

public class DecodeString {

    @Test
    public void test() {
        String s = "3[a]2[bc]";
        System.out.println(decodeString(s));
    }

    @Test
    public void test2() {
        String s = "3[a2[c]]";
        System.out.println(decodeString(s));
    }

    public String decodeString(String s) {
        Stack<Integer> countStack = new Stack<>();
        Stack<String> stringsStack = new Stack<>();

        int index = 0;
        String result = "";
        while (index < s.length()) {
            if (Character.isDigit(s.charAt(index))) {
                int count = 0;
                while (Character.isDigit((s.charAt(index)))) {
                    int numericValue = Character.getNumericValue(s.charAt(index)); // equals to int i = s.charAt(index) -'0';
                    count = count*10 +numericValue;
                    index++;
                }
                countStack.push(count);
            }
            else if(s.charAt(index)=='['){
                stringsStack.push(result);
                result = "";
                index++;
            }
            else if(s.charAt(index)==']'){
                StringBuilder builder = new StringBuilder(stringsStack.pop());
                int pop = countStack.pop();
                for (int i = 0;i<pop;i++){
                    builder.append(result);
                }
                result=builder.toString();
                index++;
            }
            else result+=s.charAt(index++);
        }
        return result;
    }
}
