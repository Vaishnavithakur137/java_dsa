package dsa_love.string;

//lec 52 
//remove all ocuurences of substring  
//leetcode 1910 

public class s4 {
    // time complexity : O(n * m)
    // space complexity : O(n)
    static String removeOcuurences(String s, String part) {
        // serach
        // remove
        // repeat until no more occuurences are found
        while (s.contains(part)) {
            int index = s.indexOf(part);
            s = s.substring(0, index) + s.substring(index + part.length());
        }
        return s;

    }

    public static void main(String[] args) {
        String s = "pqxpqpqypqpqzpqpq";
        String p = "pq";
        System.out.println(removeOcuurences(s, p));

    }

}
