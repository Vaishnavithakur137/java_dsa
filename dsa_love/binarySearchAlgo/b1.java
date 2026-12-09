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
            if (nums[mid] <= target) {
                ans = mid;
                s = mid + 1;
            } else {
                e = mid - 1;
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
        return last - first + 1;
    }

    public static void main(String[] args) {
        int[] arr = { 2, 2, 4, 4, 4, 6, 7, 8, 8, 8, 8, 8, 9 };
        int target = 2;
        System.out.println(getLowerBound(arr, target));
        System.out.println(getUpperBound(arr, target));
        System.out.println(countFreq(arr, target));
    }

}
