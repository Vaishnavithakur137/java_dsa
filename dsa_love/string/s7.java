package dsa_love.string;

//lec 53 
// string compression 
// leetcode 443
// very imp question for interviews 

public class s7 {
    static int compress(char[] chars) {
        int readIndex = 0;
        int writeIndex = 0;

        while (readIndex < chars.length) {
            char currentChar = chars[readIndex];
            int count = 0;
            while (readIndex < chars.length && currentChar == chars[readIndex]) {
                readIndex++;
                count++;
            }
            // now we have current character and count
            chars[writeIndex] = currentChar;
            writeIndex++;

            // now insert count
            if (count > 1) {
                String countStr = String.valueOf(count);
                for (char digit : countStr.toCharArray()) {
                    chars[writeIndex] = digit;
                    writeIndex++;
                }
            }
        }
        return writeIndex;

    }

    public static void main(String[] args) {
        char[] chars = { 'a', 'a', 'b', 'b', 'c', 'c', 'c' };

        System.out.println(compress(chars));

    }

}
