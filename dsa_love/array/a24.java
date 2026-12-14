package dsa_love.array;

//find pivot index 
//sum before that number and after that number is same find that number 
//leetcode 724 
//input: [1,7,3,6,5,6]
//output: 3
// example of prefix sum 

public class a24 {
    // approach 1 :brute force
    // time complexity : O(n^2)
    // space complecity : O(1)
    // static int findPivotIndex(int[] nums) {

    // for (int i = 1; i < nums.length; i++) {
    // int leftSum = 0;
    // int rightSum = 0;
    // for (int j = 0; j < i; j++) {
    // leftSum += nums[j];
    // }
    // for (int j = i + 1; j < nums.length; j++) {
    // rightSum += nums[j];
    // }
    // if (leftSum == rightSum) {
    // return i;
    // }
    // }

    // return -1;
    // }

    // approach 2 : left sum of all and right sum of all
    // prefix sum and suffix sum approach
    // time complexity = O(n)
    // space complexity = O(n)
    static int findPivotIndex(int[] nums) {
        int n = nums.length;
        int[] leftSum = new int[n];
        int[] rightSum = new int[n];

        leftSum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            leftSum[i] = leftSum[i - 1] + nums[i];
        }

        rightSum[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightSum[i] = rightSum[i + 1] + nums[i];
        }

        for (int i = 0; i < n; i++) {
            if (leftSum[i] == rightSum[i]) {
                return i;
            }
        }
        return -1;

    }

    // // approach 3
    // // time complexity : O(n)
    // // space complexity : O(1) -- to avoid space which was used in prefix sum
    // suffix
    // // sum approach
    // static int findPivotIndex(int[] nums) {

    // int totalSum = 0;
    // int leftSum = 0;

    // for (int num : nums) {
    // totalSum += num;
    // }

    // for (int i = 0; i < nums.length; i++) {

    // int rightSum = totalSum - leftSum - nums[i];

    // if (leftSum == rightSum) {
    // return i;
    // }

    // leftSum += nums[i];
    // }

    // return -1;
    // }

    public static void main(String[] args) {
        int[] nums = { 1, 7, 3, 6, 5, 6 };
        System.out.println(findPivotIndex(nums));
    }

}
