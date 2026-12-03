package dsa_love.array;

//three sum 
//leetcode 15
public class a21 {

    // brute force approach
    // nested loops
    // time complexity : O(n^3)
    // space complexity : O(1)
    static int[] threeSum(int[] nums, int target) {
        int n = nums.length;
        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int k = j + 1; k < n; k++) {
                    if (nums[i] + nums[j] + nums[k] == target) {
                        int[] ans = { i, j, k };
                        return ans;
                    }
                }
            }
        }
        int[] ans = {};
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = { 0, 1, 2, 4, 5, 6, 7, 9 };
        int target = 15;
        int res[] = threeSum(nums, target);
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + " ");
        }
    }

}

// //leetcode
// //time limit exceeded
// class Solution {
// public List<List<Integer>> threeSum(int[] nums) {

// Set<List<Integer>> output = new HashSet<>();

// int n = nums.length;
// for (int i = 0; i < n - 2; i++) {
// for (int j = i + 1; j < n - 1; j++) {
// for (int k = j + 1; k < n; k++) {
// if (nums[i] + nums[j] + nums[k] == 0) {

// List<Integer> temp = new ArrayList<>();
// temp.add(nums[i]);
// temp.add(nums[j]);
// temp.add(nums[k]);
// Collections.sort(temp);
// output.add(temp);
// }
// }
// }
// }
// return new ArrayList<>(output);

// }
// }
