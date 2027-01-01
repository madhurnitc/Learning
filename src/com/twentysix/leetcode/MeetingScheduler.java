package com.twentysix.leetcode;

import java.util.Arrays;
import java.util.List;

public class MeetingScheduler {

    public List<Integer> minAvailableDuration(int[][] slots1, int[][] slots2, int duration) {

        Arrays.sort(slots1, (s1, s2) -> s1[0]-s2[0]);
        Arrays.sort(slots2, (s1, s2) -> s1[0]-s2[0]);

        int i =0, j =0;

        while(i < slots1.length && j < slots2.length) {

            int[] A = slots1[i];
            int[] B = slots2[j];

            int overlap = Math.max(A[0], B[0]) - Math.min(A[1], B[1]);
            if( overlap >= duration) {
                return List.of(Math.max(A[0], B[0]), Math.max(A[0], B[0]) + duration);
            }else if (A[1]>=B[0]){
                i++;
            }else {
                j++;
            }
        }

        return List.of();
        
    }

}
