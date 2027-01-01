package com.twentysix.leetcode;

public class MinTimeToRepairCars {


    public long repairCars(int[] ranks, int cars) {
        int minRank = Integer.MAX_VALUE;
        for (int r : ranks) {
            minRank = Math.min(minRank, r);
        }

        long lo = 1;
        long hi = (long) minRank * cars * cars; 

        while (lo < hi) {
            long mid = lo + (hi-lo)/2;
            if(canRepair(ranks, cars, mid)){
                hi = mid;
            }else {
                lo = mid+1;
            }
        }
        return lo;
    }

    private boolean canRepair(int[] ranks, int cars, int mid) {
        long total= 0;
        for(int rank : ranks) {
            total += (long)Math.sqrt(mid/rank);
        }

        return total >= cars;
    }

    
}
