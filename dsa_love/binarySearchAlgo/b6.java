package dsa_love.binarySearchAlgo;

//lec 41 binary search hard problems 
// book allocation problem (similar problems - painters partition , aggresive cows )
// min of max find karna hai
// use binary search on answer when min of max or max of min is aksed 
//gfg - https://www.geeksforgeeks.org/problems/allocate-minimum-number-of-pages/?
// leetcode 1011 - capacity to ship packages within D days

public class b6 {
    // approach 1 : brute force
    // generate all possible ways to allocate books to students
    // calculate the maximum number of pages for each allocation
    // return the minimum of these maximums

    // time complexity : O(N^K) exponential time complexity
    // space complexity : O(k)

    // static int findPages(int[] arr, int k) {
    // int n = arr.length;
    // if (k > n) {
    // return -1;
    // }
    // return solve(arr, 0, k);
    // }

    // static int solve(int[] arr, int index, int studentsLeft) {
    // int n = arr.length;
    // // Base case: only 1 student left, they must take all remaining books
    // if (studentsLeft == 1) {
    // int sum = 0;
    // for (int i = index; i < n; i++) {
    // sum += arr[i];
    // }
    // return sum;
    // }

    // int minOfMax = Integer.MAX_VALUE;
    // int currentSum = 0;

    // // Current student takes arr[index..i], leaving at least (studentsLeft - 1)
    // // books
    // for (int i = index; i <= n - studentsLeft; i++) {
    // currentSum += arr[i];
    // int restMax = solve(arr, i + 1, studentsLeft - 1);
    // int maxPages = Math.max(currentSum, restMax);
    // minOfMax = Math.min(minOfMax, maxPages);
    // }
    // return minOfMax;
    // }

    // optimal approach
    // binary search on answer
    // answer space will be from 1 to total of all
    // check mid is a valid answer or not (helper function)
    // if mid is not a valid answer then search in right half
    // if mid is valid then store and go to left side

    // time complexity = O(N)
    // space complexity = O(1)
    static int findPages(int[] arr, int k) {
        int n = arr.length;
        int ans = -1;
        if (k > n) {
            return -1;
        }
        int start = 1;
        int end = 0;
        for (int i = 0; i < n; i++) {
            end += arr[i];
        }
        System.out.println("start: " + start + " end: " + end);
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (isValid(arr, k, mid)) {
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return ans;
    }

    static boolean isValid(int[] arr, int k, int mid) {
        // check whether mid is valid or not
        // this is brute
        // using greedy like approach
        int studentsRequired = 1;
        int pages = 0;

        for (int i = 0; i < arr.length; i++) {
            if (pages + arr[i] <= mid) {
                // current book can be assigned
                pages = pages + arr[i];
            } else {
                studentsRequired++;
                if (studentsRequired > k || arr[i] > mid) {
                    return false;
                } else {
                    pages = 0;
                    pages = pages + arr[i];
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] arr = { 12, 34, 67, 90 };
        int k = 2;
        System.out.println("Minimum of max pages: " + findPages(arr, k));
    }

}
