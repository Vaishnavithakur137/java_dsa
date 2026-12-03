package dsa_love.array;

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
    // if (nums[i] + nums[j] == target) {
    // int ans[] = { i, j };
    // return ans;
    // }

    // }
    // }
    // int ans[] = {};
    // return ans;
    // }

    // approach 2 :
    // use hash map
    // insert all the elements in hash map
    // time complexity = o(n)
    // space complexity = o(n)
    static int[] twoSum(int[] nums, int target) {
    }

    public static void main(String args[]) {
        int[] nums = { 1, 2, 3, 4, 5, 6 };
        int target = 10;
        int arr[] = twoSum(nums, target);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }

}
