package dsa_love.array;

//lec 32
//maximum subarray 
//kadane's algorithm 
//leetcode 53
//Input: nums = [5,4,-1,7,8]
//Output: 23

public class a26 {
    // brute force can be two nested loops and find all appears -> O(N^2)

    // better kadanes approach
    // logic : initially when sum = 0, sum = sum + arr[i]
    // if sum > maxsum then change maxsum = sum
    // if at any point sum <= 0 then sum = 0 and continue

    // time complexity: O(n)
    // space complexity: O(1)

    static int maxSubarray(int[] nums) {
        int sum = 0;
        int maxi = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            // step 1 : sum create
            sum = sum + nums[i];

            // step 2: maxi update
            maxi = Math.max(maxi, sum);

            // step 3: check if sum is negative
            if (sum < 0) {
                sum = 0;
            }
        }
        return maxi;

    }

    public static void main(String[] args) {
        // int[] nums = { 5, 4, -1, 7, 8 };
        int[] nums = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        System.out.println(maxSubarray(nums));

    }

}
