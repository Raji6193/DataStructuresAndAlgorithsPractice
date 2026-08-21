package DataStructuresAndAlgorithmsPractice.Recursion;

import org.junit.Test;

public class SumofnaturalNumbersUpToN {
    @Test
    public void test() {
        int n = 5;
        System.out.println(sum(n));
    }

    @Test
    public void test1() {
        int n = 5;
        System.out.println(sumOpp(0,n));
    }

    public int sum(int n) {
        if(n == 0)
            return 0;
        return sum(n-1)+n;
    }

    public int sumOpp(int index, int n) {
        if(index == n)
            return n;
        return sumOpp(index+1,n)+n;
    }
}
