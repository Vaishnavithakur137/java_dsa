package dsa_love.array;

import java.util.HashMap;

//find first repeating element 
//{1,2,3,3,4,5,5} -> 3
//leetcode similar problem number 217 

public class a23 {

    // approach 1 brute force :
    // two for loops chekc fo repeating
    // time complexity : O(n^2)
    // space complecity :O (1)

    // // // approach 2 :two pointer
    // //not optimum
    // static int findFirstRepeatingElement(int[] nums) {
    // int i = 0;
    // int j = 1;

    // while (i < nums.length - 1 && j < nums.length) {
    // // if two number at i and j position are equal then return
    // if (nums[i] == nums[j]) {
    // return nums[i];
    // }
    // // if not equal then increment j
    // j++;

    // // if j reaches end then increment i
    // if (j == nums.length) {
    // i++;
    // j = i + 1;
    // }
    // }

    // return -1;
    // }

    // approach 3 using hashmap
    // time complexity : O(n)
    // space complecity : O(n)
    static int findFirstRepeatingElement(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        // frequency store
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // iterate through array and check for repeating element
        for (int i : nums) {
            if (freq.get(i) > 1) {
                return i;
            }
        }

        return -1;

    }

    public static void main(String[] args) {
        int[] nums = { 1, 2, 2, 3, 3, 4, 5, 5 };
        System.out.println(findFirstRepeatingElement(nums));
    }

}
