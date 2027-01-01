package com.twentysix.leetcode;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringwithAtmostKDistinct {
    public int lengthOfLongestSubstringTwoDistinct(String s) {

        if( s== null || s.length() == 0) {
            return 0;
        }
        int start = 0;
        int maxLen = 0;
        Map<Character, Integer> freq = new HashMap<>();

        for(int end =0; end<s.length(); end++) {
            freq.put(s.charAt(end), freq.getOrDefault(s.charAt(end), 0)+1);
            while(freq.size() > 2) {
                freq.put(s.charAt(start), freq.get(s.charAt(start))-1);
                if(freq.get(s.charAt(start)) == 0) {
                    freq.remove(s.charAt(start));
                }
                start++;
            }
            maxLen = Math.max(maxLen, end-start+1);
        }

        return maxLen;
    }

    public static void main(String[] args) {
        new LongestSubstringwithAtmostKDistinct().lengthOfLongestSubstringTwoDistinct("ccaabbb");
    }
}
