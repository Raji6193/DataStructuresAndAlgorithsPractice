package DataStructuresAndAlgorithmsPractice.Greedy;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;

public class JobSequencing {
    @Test
    public void test() {
        int[] profits = {20, 10, 40, 30};
        int[] deadlines = {4, 1, 1, 1};
        System.out.println(jobSequencing(profits, deadlines));
    }

    public ArrayList<Integer> jobSequencing(int[] profits, int[] deadlines) {
        int[][] jobs = new int[deadlines.length][2];
        for (int i = 0; i < deadlines.length; i++) {
            jobs[i] = new int[]{deadlines[i], profits[i]}; // {{4,20},{1,10},{1,40},{1,30}}
        }

        Arrays.sort(jobs, (a, b) -> b[1] - a[1]); // {{1,40},{1,30},{4,20},{1,10}}

        int maxDeadline = Integer.MIN_VALUE;
        for (int i = 0; i < deadlines.length; i++) {
            maxDeadline = Math.max(maxDeadline, deadlines[i]);
        }
        int[] scheduler = new int[maxDeadline + 1];
        int totalProfit = 0, count = 0;
        for (int i = 0; i < jobs.length; i++) {
            int deadline = jobs[i][0]; // {1,40} deadline = 1, Profit = 40
            for (int j = deadline; j > 0; j--) {
                if (scheduler[j] == 0) {
                    scheduler[j] = jobs[i][0]; // scheduler[1] = 40
                    totalProfit += jobs[i][1];
                    count++;
                    break;
                }
            }
        }
        ArrayList<Integer> result = new ArrayList<>();
        result.add(count);
        result.add(totalProfit);
        return result;
    }
}
