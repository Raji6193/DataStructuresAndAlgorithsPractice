package DataStructuresAndAlgorithmsPractice.Recursion;

import org.junit.Test;

public class Factorial {

    @Test
    public void test() {
        int n=5;
        System.out.println(factorial(2));
    }

    public int factorial(int n) {
        if(n == 1 || n==0)
            return 1;
        return factorial(n-1)*n;
    }
}
