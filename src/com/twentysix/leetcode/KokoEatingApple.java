package com.twentysix.leetcode;

import java.util.Arrays;

public class KokoEatingApple {

        public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = Arrays.stream(piles).max().getAsInt();

        while (left<right) {
            int mid = left + (right -left)/2;
            if(timeTaken(piles, mid) > h) {
                left = mid+1;
            }else {
                right = mid;
            }
        }
        return left;
    }

    private int timeTaken(int[] piles, int rate){
        int time = 0;

        for(int pile : piles) {
            time +=  (pile + rate-1)/rate;
        }

        return rate;
    }

    public static void main(String[] args) {
        new KokoEatingApple().minEatingSpeed(new int[] {3,6,7,11}, 8);
    }

}
