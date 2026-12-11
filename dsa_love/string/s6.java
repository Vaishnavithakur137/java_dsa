package dsa_love.string;

//lec 53
//remove all adjacent duplicate characters in a string
// leetcode 1047

public class s6 {

    static String removeDuplicates(String s) {
        // approach : if ans empty then append current char
        // if the righmost char == current char then delete
        // if not equal then append

        // time complexity : O(N)
        // space complexity : O(N)

        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ans.length() > 0 && ans.charAt(ans.length() - 1) == ch) {
                ans.deleteCharAt(ans.length() - 1);
            } else {
                ans.append(ch);
            }
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        String s = "azxxzy";
        System.out.println(removeDuplicates(s));

    }

}
