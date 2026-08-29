package DataStructuresAndAlgorithmsPractice.Greedy;

import org.junit.Test;

public class GasStation {
    //leet code 134

    @Test
    public void test() {
        int[] gas = {1, 2, 3, 4, 5};
        int[] cost = {3, 4, 5, 1, 2};
        System.out.println(canCompleteCircuit(gas, cost));
    }

    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0;
        int totalCost = 0;
        int netGas = 0;
        int start = 0;

        for (int i = 0; i < gas.length; i++) {
            totalGas += gas[i];
            totalCost += cost[i];
        }
        if (totalGas < totalCost) return -1;
        for (int i = 0; i < gas.length; i++) {
            netGas += gas[i] - cost[i];
            if (netGas < 0) {
                start = i + 1;
                netGas = 0;
            }
        }
        return start;
    }
}
