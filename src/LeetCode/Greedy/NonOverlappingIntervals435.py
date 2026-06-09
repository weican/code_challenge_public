class Solution:
    def eraseOverlapIntervals(self, intervals: List[List[int]]) -> int:
        intervals.sort(key=lambda x:x[1] )

        endtime = intervals[0][1]
        count = 0

        for i in range(1, len(intervals)):
            if intervals[i][0] < endtime:
                count+=1
            else:
                endtime = intervals[i][1]
        return count
