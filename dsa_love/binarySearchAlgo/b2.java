package dsa_love.binarySearchAlgo;

//lec 38 
// peak index in mountain array 
// Leetcode 852
// You are given an integer array arr of length n.

// A mountain array is an array that:

// arr.length >= 3
// There exists some i with 0 < i < n - 1 such that:
// arr[0] < arr[1] < ... < arr[i - 1] < arr[i]
// arr[i] > arr[i + 1] > ... > arr[n - 1]

// Return the index i such that arr[i] is the peak element.

public class b2 {
    // approach
    // arr[mid] >= arr[mid+1] ==> descending
    // right me nahi hai sol kyuki agar mid bada hai to uske right me descending
    // order hoga
    // store kar lo aur chalo left ki taraf
    // go to left that is end = mid -1
    // arr[mid] < arr[mid+1] ==> ascending
    // left me nahi hai sol kyuki agar mid chota hai to uske left me ascending order
    // hoga
    // go to right that is start = mid + 1

    static int peakIndexInMountainArray(int[] nums) {
        int n = nums.length;
        int start = 0;
        int end = n - 1;
        int ans = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mid < n - 1 && nums[mid] < nums[mid + 1]) { // to avoid index out of bound error
                // ascending order part go to right
                start = mid + 1;
            } else {
                // descending order part go to left
                // mid could be the answer
                ans = mid;
                // right is descending if there is number bigger that this then it must be in
                // left go to left
                end = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = { 0, 1, 2, 3, 5, 6 };
        System.out.println(peakIndexInMountainArray(nums));

    }

}
