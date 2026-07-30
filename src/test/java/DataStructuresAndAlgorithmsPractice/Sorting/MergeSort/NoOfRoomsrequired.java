package DataStructuresAndAlgorithmsPractice.Sorting.MergeSort;

import org.junit.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NoOfRoomsrequired {
    @Test
    public void testNoofRoomsRequired() {
        List<Interval> interval = new ArrayList<>(List.of(
                new Interval(0, 40),
                new Interval(5, 10),
                new Interval(15, 20)
        ));
        System.out.println(noofRoomsRequiredForThemeeting(interval));
    }

    @Test
    public void testNoofRoomsRequired3() {
        List<Interval> interval = new ArrayList<>(List.of(
                new Interval(1, 5),
                new Interval(2, 6),
                new Interval(3, 7),
                new Interval(4, 8),
                new Interval(5, 9)
        ));
        System.out.println(noofRoomsRequiredForThemeeting(interval));
    }

    @Test
    public void testNoofRoomsRequired2() {
        List<Interval> interval = new ArrayList<>(List.of(
                new Interval(4, 9)
        ));
        System.out.println(noofRoomsRequiredForThemeeting(interval));
    }

    public int noofRoomsRequiredForThemeeting(List<Interval> intervals) {
        if (intervals.size() == 1)
            return 1;
        else if (intervals.isEmpty())
            return 0;

        intervals.sort((a, b) -> {
            if (a.start != b.start) return a.start - b.start;
            else return a.end - b.end;
        });

        intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        List<Integer> endTimeList = new ArrayList<>();
        endTimeList.add(intervals.get(0).end);

        for (int i = 1; i < intervals.size(); i++) {
            Collections.sort(endTimeList);
            if (intervals.get(i).start >= endTimeList.get(0)) {
                endTimeList.remove(0);
                endTimeList.add(intervals.get(i).end);
            } else {
                endTimeList.add(intervals.get(i).end);
            }
        }
        return endTimeList.size();
    }
}
