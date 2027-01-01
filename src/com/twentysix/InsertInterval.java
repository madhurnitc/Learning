package com.twentysix;

import java.util.ArrayList;
import java.util.List;

public class InsertInterval {
    public int[][] insertIntervals(int[][] intervals, int[] newInterval) {
        // Your code goes here
        if(intervals == null || intervals.length ==0) {
            return new int[][]{newInterval};
        }
        int idx =0;
        List<int[]> result = new ArrayList<>();
        while(intervals[idx][1]<newInterval[1]){
            result.add(intervals[idx]);
            idx++;
        }
        while(intervals[idx][1]<= newInterval[0]){
            newInterval[0] = Math.min(intervals[idx][0], newInterval[0]);
            newInterval[1] = Math.max(intervals[idx][1], newInterval[1]);
            idx++;
            
        }
        result.add(newInterval);
        while(idx<intervals.length){
            result.add(intervals[idx]);
            idx++;
        }

        return result.toArray(new int[result.size()][]);
        
    }
}
