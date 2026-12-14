package dsa_love.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//three sum 
//leetcode 15
public class a21 {

    // brute force approach
    // nested loops
    // time complexity : O(n^3)
    // space complexity : O(1)
    // static int[] threeSum(int[] nums, int target) {
    // int n = nums.length;
    // for (int i = 0; i < n - 2; i++) {
    // for (int j = i + 1; j < n - 1; j++) {
    // for (int k = j + 1; k < n; k++) {
    // if (nums[i] + nums[j] + nums[k] == target) {
    // int[] ans = { i, j, k };
    // return ans;
    // }
    // }
    // }
    // }
    // int[] ans = {};
    // return ans;
    // }

    // better approach
    // hashmap
    // time complexity : O(n^2)
    // space complexity : O(n)
    static int[] threeSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                int complement = target - nums[i] - nums[j];
                if (map.containsKey(complement)) {
                    int[] ans = { i, j, map.get(complement) };
                    return ans;
                }
                map.put(nums[j], j);
            }
        }
        return new int[] {};
    }

    // leetcode all unique triplets with sum 0
    // two pointers approach - optimal
    // time complexity: O(n^2)
    // space complexity: O(1)
    static List<List<Integer>> threeSum2(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int j = i + 1;
            int k = nums.length - 1;
            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[j], nums[k]));
                    while (j < k && nums[j] == nums[j + 1]) {
                        j++;
                    }
                    while (j < k && nums[k] == nums[k - 1]) {
                        k--;
                    }
                    j++;
                    k--;
                } else if (sum > 0) {
                    k--;
                } else {
                    j++;
                }
            }
        }
        return result;
    }

    // hashmap approach
    // leetcode 15 three sum
    // time complexity : O(n^2)
    // space complexity : O(n)
    // static List<List<Integer>> threeSum2(int[] nums) {
    // List<List<Integer>> result = new ArrayList<>();
    // Set<List<Integer>> unique = new HashSet<>();

    // for (int i = 0; i < nums.length; i++) {

    // HashMap<Integer, Integer> map = new HashMap<>();

    // for (int j = i + 1; j < nums.length; j++) {

    // int complement = -nums[i] - nums[j];

    // if (map.containsKey(complement)) {

    // List<Integer> triplet = Arrays.asList(
    // nums[i], nums[j], complement);

    // Collections.sort(triplet);
    // unique.add(triplet);
    // }

    // map.put(nums[j], j);
    // }
    // }

    // result.addAll(unique);
    // return result;

    // }

    public static void main(String[] args) {
        int[] nums1 = { 0, 1, 2, 4, 5, 6, 7, 9 };
        int target = 15;
        int res[] = threeSum(nums1, target);
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }

        System.out.println();
        int[] nums = { -1, 0, 1, 2, -1, -4 };
        List<List<Integer>> res2 = threeSum2(nums);
        System.out.println(res2);
    }

}
