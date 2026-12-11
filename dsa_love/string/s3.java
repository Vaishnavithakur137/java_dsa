package dsa_love.string;

import java.util.HashMap;

//lec 51 
// most frequent character in string 
// alphabetical order me jo first aayega wo print karo if there is tie
// leetcode problem 1604. Alert Using Same Key-Card Three or More Times
public class s3 {
    static char getMaxChar(String s) {
        int[] freq = new int[26];
        // traverse over string and update their frequency accordingly
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            freq[c - 'a']++;

        }
        // find maximum frequency
        int maxFreq = -1;
        char ans = 'a';

        for (int i = 0; i < 26; i++) {
            if (freq[i] > maxFreq) {
                maxFreq = freq[i];
                ans = (char) ('a' + i);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String s = "vaishnavi";
        System.out.println(getMaxChar(s));
    }

}
