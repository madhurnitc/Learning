package com.twentysix.leetcode;

public class KthSmallestSubArraySum {

    public int kthSmallestSubarraySum(int[] nums, int k) {

        int lo = Integer.MAX_VALUE, hi = 0;

        for(int num: nums) {
            lo = Math.min(lo, num);
            hi += num;
        }

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (countAtMost(nums, mid) >= k) {
                hi = mid;           // mid might be the answer, or the answer is smaller
            } else {
                lo = mid + 1;       // too few subarrays <= mid, answer must be larger
            }
        }
        return lo;
        
    }

    private int countAtMost(int[] nums, int mid) {
        // TODO Auto-generated method stub
        int start = 0;
        int sum =0;
        int count = 0;

        for(int end = 0; end<nums.length; end++) {
            sum+=nums[end];

            while(sum>mid) {
                sum -= nums[start++];
            }
            count+= end-start+1;

        }
        return count;
    }
}
