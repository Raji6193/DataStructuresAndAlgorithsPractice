package DataStructuresAndAlgorithmsPractice.Recursion;

import org.junit.Test;

public class FibonocciSeries {

    /*
    fib(5)
    = fib(4) + fib(3)
    = (fib(3) + fib(2)) + (fib(2) + fib(1))
    = ((fib(2) + fib(1)) + (fib(1) + fib(0)))
      +
      ((fib(1) + fib(0)) + fib(1))
     */
    @Test
    public void test() {
        int n = 8;
        System.out.println(fiboSeries(n));
    }

    public int fiboSeries(int n) {
        if (n == 1 || n == 0)
            return n;
        System.out.println(n);
        return fiboSeries(n - 1) + fiboSeries(n - 2);
    }
}
