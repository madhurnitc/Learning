package com.twentysix.leetcode;

import java.util.HashMap;
import java.util.Map;

public class MinimumSubsctringWindow {
    public String minWindow(String s, String t) {

        if (s == null || s.isEmpty() || t == null || t.isEmpty()) {
            return "";
        }

        Map<Character, Integer> map = new HashMap<>();

        for(int i = 0 ; i < t.length() ; i++) {
            char tChar = t.charAt(i);
            map.put(tChar, map.getOrDefault(tChar,0) + 1);
        }

        int start =0;
        int minWindowlength = Integer.MAX_VALUE;
        int missing = t.length();
        int bestStart = 0 ;

        for(int end = 0; end < s.length(); end++){
            char c = s.charAt(end);
            if(map.containsKey(c)){
                map.put(c, map.get(c)-1);
                missing--;
            }

            while(missing == 0) {
                int len = end-start+1;
                if(len < minWindowlength) {
                    minWindowlength = len;
                    bestStart = start;

                }
                char out = s.charAt(start);
                if(map.containsKey(out)) missing++;
                start++;
            }
        }
        return minWindowlength == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + minWindowlength);
    }
}
