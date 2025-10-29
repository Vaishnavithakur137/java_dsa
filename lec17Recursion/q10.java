package lec17Recursion;

public class q10 {
    public static void printPermutations(String str, String permutation){
        if(str.length() ==0){
            System.out.println(permutation);
            return;
        }
        for (int i=0; i<str.length(); i++){
            char currentChar = str.charAt(i);
            String newsString = str.substring(0, i) + str.substring(i+1);
            printPermutations(newsString, permutation+currentChar);
        }
    }
    public static void main(String args[]){
        String str ="abc";
        printPermutations(str, "");
        
    }
}
