package dsa_love.array;

//remove duplicates from sorted array 
// and return length of new array 
//{1,2,2,2,3,4,5} -> {1,2,3,4,5}    length = 5 
//leetcode 26

public class a22 {
    public static int removeDuplicates(int[] nums) {
        // approach 1: using hash map
        // store countig and write unique elements

        // approach 2 : two pointer approach
        // if arr[i] == arr[j] then skip and j++
        // else i++ and insert j value there and j++
        // finally return i+1

        // time complexity : O(n)
        // space complexity : O(1)

        int i = 0;
        int j = 1;
        while (j < nums.length) {
            if (nums[i] == nums[j]) {
                j++;
            } else {
                i++;
                nums[i] = nums[j];
                j++;
            }
        }
        return i + 1;

    }

    public static void main(String[] args) {
        int[] nums = { 1, 1, 1, 2, 2, 3, 4, 5, 5, 6, 6, 6, 7, 8, 8, 8, 8 };
        int len = removeDuplicates(nums);
        System.out.println(len);

    }
}
