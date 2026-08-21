package DataStructuresAndAlgorithmsPractice.Recursion;

import org.junit.Test;

public class Stringreversal {
    @Test
    public void test() {
        String s = "abc";
        System.out.println(reverse(s));
    }

    public String reverse(String s) {
        //base case
        if (s.length() == 1)
            return s;
        //logic
        return reverse(s.substring(1))+s.charAt(0);
    }
}
