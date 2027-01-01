package com.twentysix.leetcode;

class StringIterator {

    private final String s;
    private int pos;
    private long remaining;
    private char curChar;

    public StringIterator(String compressedString) {
        this.s = compressedString;
        pos = 0;
        remaining =0;
        curChar = ' ';
    }
    
    public char next() {
        if(!hasNext()) {
            return ' ';
        }
        remaining--;
        return curChar;
    }
    
    public boolean hasNext() {
        while(remaining == 0 && pos< s.length()){
            curChar = s.charAt(pos++);
            long count = 0;
            while (pos < s.length() && Character.isDigit(s.charAt(pos))) {
                count = count * 10 + (s.charAt(pos++) - '0');
            }
            remaining = count;
        }
        return remaining > 0;
    }

    public static void main(String[] args) {
        StringIterator stringIterator = new StringIterator("L1e2t1C1o1d1e1");
        System.out.println(stringIterator.next());
        System.out.println(stringIterator.next());
        System.out.println(stringIterator.next());
        System.out.println(stringIterator.next());
        System.out.println(stringIterator.next());
        System.out.println(stringIterator.next());
        System.out.println(stringIterator.hasNext());
        System.out.println(stringIterator.next());
        System.out.println(stringIterator.hasNext());
    }
}

/**
 * Your StringIterator object will be instantiated and called as such:
 * StringIterator obj = new StringIterator(compressedString);
 * char param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */