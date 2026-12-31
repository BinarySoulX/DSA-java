class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int validIntervals = 1;
        int lastEndTime = intervals[0][1];

        for (int pass = 1; pass < n; ++pass) {
            if (lastEndTime <= intervals[pass][0]) {
                ++validIntervals;
                lastEndTime = intervals[pass][1];
            }
        }

        return n - validIntervals;
    }
}