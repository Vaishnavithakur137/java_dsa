package dsa_love.string;

//lec 14 

public class s1 {
    public static void main(String[] args) {
        String name = "Vaishnavi";

        // print each character of string
        // time complexity O(n)
        // space complexity O(1)
        for (int i = 0; i < name.length(); i++) {
            System.out.println(name.charAt(i));
        }

        // count length of string without using length()
        char[] ch = name.toCharArray();
        System.out.println("length of string " + ch.length);

        // count vowels in string
        int count = 0;
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        System.out.println("number of vowels " + count);

        // number of consonants
        System.out.println("number of consonants " + (name.length() - count));

        // reverse the string
        StringBuilder sb = new StringBuilder(name);
        sb.reverse();
        System.out.println("reverse the string " + sb);

        // usng two pointer
        int left = 0;
        int right = name.length() - 1;
        while (left < right) {
            char lf = name.charAt(left);
            char rt = name.charAt(right);

            char temp = lf;
            lf = rt;
            rt = temp;

            left++;
            right--;
        }
        System.out.println("reverse the string " + name);

        // using for loop
        String reverse = "";
        for (int i = name.length() - 1; i >= 0; i--) {
            reverse = reverse + name.charAt(i);
        }
        System.out.println("reverse the string " + reverse);

        // palindrome checker
        if (name.equals(reverse)) {
            System.out.println("palindrome");
        } else {
            System.out.println("not a palindrome");
        }

    }

}
