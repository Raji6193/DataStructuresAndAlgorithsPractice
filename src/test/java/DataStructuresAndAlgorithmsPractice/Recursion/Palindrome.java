package DataStructuresAndAlgorithmsPractice.Recursion;

import org.junit.Test;

public class Palindrome {
    @Test
    public void test() {
        String s = "madam";
        System.out.println(palindrome(s));
    }

    public boolean palindromeHelper(String s, int left, int right) {
        //base case
        if (left >= right)
            return true;
        //logic
        if(s.charAt(left)!= s.charAt(right))
            return false;
        //recurrence relation
        return palindromeHelper(s,left+1, right-1);
    }

    public boolean palindrome(String s) {
        if(s.length()==1)
            return true;
        return palindromeHelper(s, 0, s.length()-1);
    }
}
