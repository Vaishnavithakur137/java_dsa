package dsa_love.binarySearchAlgo;

//lec 37 
// calculate number of occurences 
// given sorted array with repeating elements 
//you have to find number of times element is present in array 
// example {2,2,4,4,4,6,7,8,8,8,8,8,8,9}  target = 8
// ans : 6
// leetcode problem no 34. find first and last position of element in sorted array

public class b1 {

    // brute force approach
    // time complexity O(n)
    // space complexity O(1)

    // static int countFreq(int[] nums, int target) {
    // int count = 0;
    // for (int i = 0; i < nums.length; i++) {
    // if (nums[i] == target) {
    // count++;
    // }
    // }
    // return count;
    // }

    // optimal
    // if number is presrnt in array
    // lower bound : first occurence -> smallest index where num is >= target ->
    // arr[mid] >= target
    // Start from the left and find the first position where the value is not
    // smaller than the target.
    // we store mid in answer and try to find
    // upper bound : last occurence-> largest index where num is <= target
    // if number not present then just badi balur for upper bound and just choti
    // value as lower bound

    // time complexity O(log n)
    // space complexity O(1)
    static int getLowerBound(int[] nums, int target) {
        int n = nums.length;
        int start = 0;
        int end = n - 1;
        int ans = n;

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] >= target) {
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return ans;

    }

    // time complexity O(log n)
    // space complexity O(1)
    static int getUpperBound(int[] nums, int target) {
        int n = nums.length;
        int s = 0;
        int e = n - 1;
        int ans = n;

        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (nums[mid] > target) {
                ans = mid;
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }
        return ans;

    }

    // time complexity O(log n)
    // space complexity O(1)
    static int countFreq(int[] nums, int target) {
        int first = getLowerBound(nums, target);
        int last = getUpperBound(nums, target);
        if (first == -1)
            return 0;
        return last - first;
    }

    public static void main(String[] args) {
        int[] arr = { 2, 2, 4, 4, 4, 6, 7, 8, 8, 8, 8, 8, 9 };
        int target = 2;
        System.out.println("lower bound " + getLowerBound(arr, target));
        System.out.println("upper bound " + getUpperBound(arr, target));
        System.out.println("count freq " + countFreq(arr, target));
    }

}

// Lower Bound does not necessarily mean the first occurrence of the target.
// It means the first position where value is greater than or equal to the
// target.
// If target = 5, our array does not contain 5. But Lower Bound still exists!
// It will return index 5, because the value at index 5 is 6, the first value
// greater than or equal to 5.
// Lower Bound: First value greater than or equal to 5.

// That value is 6, at index 5.

// Upper Bound: First value strictly greater than 5.

// That value is also 6, at index 5.

// Therefore:
// lowerBound = 5;
// upperBound = 5;

// frequency = 5 - 5 = 0;

// Problem Concept
// First occurrence of an element Lower Bound
// Last occurrence of an element Upper Bound - 1
// Count occurrences in sorted array Upper Bound - Lower Bound
// Search Insert Position (LeetCode 35) Lower Bound
// Find first element greater than target Upper Bound
// Find first and last position (LeetCode 34) Lower Bound + Upper Bound