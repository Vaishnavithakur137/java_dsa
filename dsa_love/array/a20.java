package dsa_love.array;

import java.util.Arrays;
import java.util.HashMap;

//love babbar lec 30 
//two sum 
//leetcode 1
public class a20 {

    // //approach 1 : brute force move two pointers to make pairs and there sum and
    // compare with target
    // //time complexity = o(n^2)
    // //space complexity = o(1)
    // static int[] twoSum(int[] nums, int target) {
    // for (int i = 0; i < nums.length - 1; i++) {
    // for (int j = i + 1; j < nums.length; j++) {
    // if (i == j)
    // continue;
    // if (nums[i] + nums[j] == target) {
    // int ans[] = { i, j };
    // return ans;
    // }

    // }
    // }
    // int ans[] = {};
    // return ans;
    // }

    // approach 2 :better
    // use hash map
    // insert all the elements in hash map
    // time complexity = o(n)
    // space complexity = o(n)
    static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                int ans[] = { map.get(complement), i };
                return ans;
            }
            map.put(nums[i], i);
        }
        return new int[] {};
    }

    // approach 3: two pointers (this works for sorted array&
    // for unsorted we need to sort it first which take O(n logn))
    // time complexity : O(n)
    // space complexity : O(1)
    // static int[] twoSum(int[] nums, int target) {
    // int i = 0;
    // int j = nums.length - 1;
    // while (i < j) {
    // if (nums[i] + nums[j] == target) {
    // int ans[] = { i, j };
    // return ans;
    // } else if (nums[i] + nums[j] < target) {
    // i++;
    // } else {
    // j--;
    // }
    // }
    // int ans[] = {};
    // return ans;
    // }

    public static void main(String args[]) {
        int[] nums = { 1, 2, 3, 4, 5, 6 };
        int target = 10;
        int arr[] = twoSum(nums, target);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }

}
