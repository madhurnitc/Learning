package com.twentysix.leetcode;

public class SubStringWithAtleastOneCharacterKTimes {


    public int numberOfSubstrings(String s, int k) {
        if(s == null || k == 0) {
            return 0;
        }
        int count = 0;
        for(int i =0; i<s.length(); i++) {

            int[] cnt = new int[26];
            for(int j = i; j<s.length(); j++){
                char c = s.charAt(j);
                int idx  = c-'a';
                cnt[idx]++;
                if(cnt[idx]==k){
                    count+= j-i+1;
                    break;
                }
            }
        }

        return count;
        
    }

    public static void main(String[] args) {
        new SubStringWithAtleastOneCharacterKTimes().numberOfSubstrings("abacb"
, 2);
    }
}
