package com.twentysix.leetcode;

public class ShipWithinDDays {

    public int shipWithinDays(int[] weights, int days) {

        int left = 0;
        int right = 0;
        for(int weight : weights) {
            right+=weight;
            left = Math.max(left, weight);
        }

        while (left < right ) {
            int mid  = left + (right -left)/2;
            if(canShip(weights, days, mid)) {
                right = mid;
            }else {
                left = mid+1;
            }
        }

        return left;
        
    }

    private boolean canShip(int[] weights, int days, int mid) {
        int totalDays = 0;
        long currentWeight =0;
        for(int weight : weights) {
            if(currentWeight + weight > mid) {
                currentWeight=weight;
                totalDays++;
            }else {
                currentWeight+=weight;
            }
        }
        return totalDays<=days;
    }
}
