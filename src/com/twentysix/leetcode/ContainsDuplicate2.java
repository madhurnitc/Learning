package com.twentysix.leetcode;

import java.util.HashMap;
import java.util.Map;

public class ContainsDuplicate2 {

    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int start =0;
        Map<Integer, Integer> map = new HashMap<>();
        for(int end = 0; end<nums.length; i++) {
            if(map.containsKey(nums[end])) {
                int i = map.get(nums[end]);
                if(end-i >= k) {
                    return true;
                }
            }
            map.put(nums[end], end);
        }
        return false;
    }

}
