import java.util.*;

public class MergeIntervals {

    public static void main(String[] args) {

        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};

        Arrays.sort(intervals, (a,b) -> a[0] - b[0]);

        List<int[]> result = new ArrayList<>();

        int[] current = intervals[0];

        for (int[] next : intervals) {

            if (current[1] >= next[0]) {
                current[1] = Math.max(current[1], next[1]);
            } 
            else {
                result.add(current);
                current = next;
            }
        }

        result.add(current);

        for (int[] arr : result) {
            System.out.println("[" + arr[0] + "," + arr[1] + "]");
        }
    }
}