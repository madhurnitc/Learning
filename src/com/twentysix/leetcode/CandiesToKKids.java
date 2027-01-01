package com.twentysix.leetcode;

public class CandiesToKKids {

    public int maximumCandies(int[] candies, long k) {

        long totalCandies =0;
        int maxPile = 0;
        for(int candy : candies) {
            totalCandies+=candy;
            maxPile = Math.max(maxPile, candy);
        }

        if(totalCandies < k) {
            return 0;
        }

        int lo =1;
        int hi = (int)Math.min(maxPile, totalCandies/k);
        int ans =0;

        while(lo < hi) {
            int mid = lo + (hi-lo)/2;
            if(canServe(candies, mid, k)) {
                ans = mid;
                lo = mid+1;
            }else {
                hi = mid-1;
            }
        }
        return ans;
    }

    private boolean canServe(int[] candies, int mid, long k) {
        int total =0;
        for(int candy : candies) {
            total += candy/mid;
            if(total >= k) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        new CandiesToKKids().maximumCandies(new int[] {4,7,5}, 16);
    }

}
