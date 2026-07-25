package DataStructuresAndAlgorithmsPractice.BinarySearch;

import org.junit.Test;

public class ArrangingCoins {
    @Test
    public void testArrangingCoins() {
        int n = 5;
        System.out.println(arrangingCoins(n));
    }

    @Test
    public void testArrangingCoinsBruteForce() {
        int n = 7;
        System.out.println(arrangingCoinsBruteForce(n));
    }

    public int arrangingCoins(int n) {

        int low = 1, high = n;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int coins = mid * (mid + 1) / 2;
            if (coins == n)
                return mid;
            if (coins < n)
                low = mid + 1;
            else high = mid - 1;
        }
        return high;
    }

    public int arrangingCoinsBruteForce(int n) {
        int row = 1;
        while (n >= row) {
            n -= row;
            row++;
        }
        return row - 1;
    }
}