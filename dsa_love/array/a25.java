package dsa_love.array;

import java.util.ArrayList;
import java.util.List;

//lec 31 
//missing elements from an array with duplicates /
//index marking technique 
//leetcode 448
//in array 1 to n numbers should be present u have to reutrn the number which is not present in array 
//eg: [4,3,2,7,8,2,3,1] -> 5,6

// logic : if array is sorted of size n then from index 0 to n-1 there will be numbers from 1 to n 
// so each number will be placed at its n -1 index so travel the array and make the index of array marked 
// whichever index are remaining at the end +1 will be the answer

// Time complexity : O(N)
// Space complexity : best case O(1) 
// Space complexity : worst case O(n)

public class a25 {
    static List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        List<Integer> ans = new ArrayList<>();

        // marking
        for (int i = 0; i < n; i++) {
            int value = Math.abs(nums[i]);
            int position = value - 1;
            if (nums[position] > 0) {
                nums[position] = -nums[position];
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                ans.add(i + 1);
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        int[] nums = { 4, 3, 2, 7, 8, 2, 3, 1 };
        System.out.println(findDisappearedNumbers(nums));
    }
}
