package DataStructuresAndAlgorithmsPractice.Sorting.MergeSort;

import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class AddMeetingsWithoutConflicts {
    @Test
    public void testmeetingsWithoutConflict() {
        List<Interval> intervals = new ArrayList<>(List.of(
                new Interval(0, 30),
                new Interval(5, 10),
                new Interval(15, 20)
        ));
        System.out.println(meetingsWithoutConflict(intervals));
    }

    @Test
    public void testmeetingsWithoutConflict3() {
        List<Interval> intervals = new ArrayList<>(List.of(
                new Interval(10, 15),
                new Interval(20, 25),
                new Interval(12, 17)
        ));
        System.out.println(meetingsWithoutConflict(intervals));
    }

    @Test
    public void testmeetingsWithoutConflict2() {
        List<Interval> intervals = new ArrayList<>(List.of(
                new Interval(5, 8),
                new Interval(9, 15)
        ));
        System.out.println(meetingsWithoutConflict(intervals));
    }

    public boolean meetingsWithoutConflict(List<Interval> intervals) {
        intervals.sort((a, b) -> {
            if (a.start != b.start) return a.start - b.start;
            else return a.end - b.end;
        });

        intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        /*Arrays.sort(intervals, (a, b) -> {
            if (a[0] != b[0]) return a[0] - b[0];
            else return a[1] - b[1];
        });

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
         */

        for (int i = 1; i < intervals.size(); i++) {
            if (intervals.get(i).start < intervals.get(i - 1).end)
                return false;
        }
        return true;
    }
}
