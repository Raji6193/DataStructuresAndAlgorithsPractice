package DataStructuresAndAlgorithmsPractice.Sorting.MergeSort;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeInterval {
    // Leet code 56
    @Test
    public void testMergeIntervals() {
        int[][] intervals = {{1, 3}, {2, 6}, {8, 10}, {15, 18}};
        System.out.println(Arrays.deepToString(mergeIntervals(intervals)));
    }

    @Test
    public void testMergeIntervals2() {
        int[][] intervals = {{1,4}, {4,5}};
        System.out.println(Arrays.deepToString(mergeIntervals(intervals)));
    }

    @Test
    public void testMergeIntervals3() {
        int[][] intervals = {{4,7}, {1,4}};
        System.out.println(Arrays.deepToString(mergeIntervals(intervals)));
    }

    public int[][] mergeIntervals(int[][] intervals) {
        //When we use the comparator operator it doesnot returns true or false instead it returns 0,1, -1

        Arrays.sort(intervals, (a, b) -> {
            if (a[0] != b[0]) return (a[0] - b[0]);
            else return (a[1] - b[1]);
        });

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int startTime = intervals[0][0];
        int endTime = intervals[0][1];

        List<List<Integer>> list = new ArrayList<>();

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= endTime)
                endTime = Math.max(endTime, intervals[i][1]);
            else {
                list.add(Arrays.asList(startTime, endTime));
                startTime = intervals[i][0];
                endTime = intervals[i][1];
            }
        }
        list.add(Arrays.asList(startTime, endTime));

        int output[][] = new int[list.size()][2];
        for (int i = 0; i < list.size(); i++) {
            output[i][0] = list.get(i).get(0);
            output[i][1] = list.get(i).get(1);
        }
        return output;
    }
}