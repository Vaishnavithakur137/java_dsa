package dsa_love.string;

//lec 51 
//reverse words in a string 
//leetcode 151 

public class s2 {
    static String reverseString(String s) {
        // trailing spaces -> start/end ignore
        // find starting point of word -> find the word -> insert in final string
        // substring j+1 to i+1
        // add space after word -> except last word and j-- & i =j

        // time complexity O (n)
        StringBuilder ans = new StringBuilder("");
        int i = s.length() - 1;
        while (i >= 0) {
            // remove all trailing spaces
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }
            // CHECK VALUE OF i
            if (i < 0) {
                break;
            }
            int j = i;
            // find tha start index of word
            while (j >= 0 && s.charAt(j) != ' ') {
                j--;
            }
            // j space index pe aaya to ruko ek word mil gaya add that word in string
            // builder
            ans.append(s.substring(j + 1, i + 1));
            // remove faltu ke spaces and add a valid 1 space
            while (j >= 0 && s.charAt(j) == ' ') {
                j--;
            }
            // if j<0 i am at first word no need to add space
            if (j >= 0) {
                ans.append(" ");
            }
            i = j;
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        String s = "my name is vaishnavi";
        System.out.println(reverseString(s));
    }

}
