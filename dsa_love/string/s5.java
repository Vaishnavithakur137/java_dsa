package dsa_love.string;

//lec 52 
// permutation in string 
//leetcode 567 

//time complexity : O(m+n) 
//space complexity : O(1)
public class s5 {
    static boolean compareFreq(int count1[], int count2[]) {
        for (int i = 0; i < 26; i++) {
            if (count1[i] != count2[i]) {
                return false;
            }
        }
        return true;
    }

    static boolean checkInclusion(String s1, String s2) {

        // approach count a -1 b -1 then check in windows if there is matching frequency
        // sliding window type
        if (s1.length() > s2.length()) {
            return false;
        }
        // s1 ka table
        int count1[] = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            count1[ch - 'a']++;
        }

        // process first window of s2
        int i = 0;
        int windowLength = s1.length();
        int count2[] = new int[26];
        while (i < windowLength) {
            char ch = s2.charAt(i);
            int index = ch - 'a';
            count2[index]++;
            i++;
        }

        // compare count1 and count2
        if (compareFreq(count1, count2) == true) {
            return true;
        } else {
            // both tables frequncy not matching
            while (i < s2.length()) {
                // move to new window
                // remove old character and add new character
                // compare again with s1
                char newChar = s2.charAt(i);
                int newCharIndex = newChar - 'a';
                count2[newCharIndex]++;

                char oldChar = s2.charAt(i - windowLength);
                int oldCharIndex = oldChar - 'a';
                count2[oldCharIndex]--;

                if (compareFreq(count1, count2) == true) {
                    return true;
                }

                i++;
            }
            return false;
        }

    }

    public static void main(String[] args) {
        String s1 = "ab";
        String s2 = "eidbaooo";
        System.out.println(checkInclusion(s1, s2));
    }

}
