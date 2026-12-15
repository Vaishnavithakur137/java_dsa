package dsa_love.binarySearchAlgo;

//lec 41 binary search hard problems 
// book allocation problem (similar problems - painters partition , aggresive cows )
// min of max find karna hai
// use binary search on answer when min of max or max of min is aksed 
//gfg - https://www.geeksforgeeks.org/problems/allocate-minimum-number-of-pages/?
// leetcode 1011 - capacity to ship packages within D days

public class b6 {
    // // approach 1 : brute force
    // // generate all possible ways to allocate books to students
    // // calculate the maximum number of pages for each allocation
    // // return the minimum of these maximums

    // // time complexity : O(N^K) exponential time complexity
    // // space complexity : O(k)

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
    // // Suppose:
    // // - Student 1 gets [12, 34, 67].
    // // - Student 2 is left.
    // // - index = 3
    // // - studentsLeft = 1
    // // Student 2 must get:
    // // arr[3] = 90
    // if (studentsLeft == 1) {
    // int sum = 0;
    // for (int i = index; i < n; i++) {
    // sum += arr[i];
    // }
    // return sum;
    // }

    // int minOfMax = Integer.MAX_VALUE;
    // int currentSum = 0; // pages assigned to current student

    // // Current student takes arr[index..i], leaving at least (studentsLeft - 1)
    // // books
    // for (int i = index; i <= n - studentsLeft; i++) {
    // currentSum += arr[i];
    // int restMax = solve(arr, i + 1, studentsLeft - 1); // maximu pages that can
    // be given to remaining students
    // int maxPages = Math.max(currentSum, restMax); // max between current students
    // and remaining students
    // minOfMax = Math.min(minOfMax, maxPages); // min of max
    // }
    // return minOfMax;
    // }

    // optimal approach
    // binary search on answer
    // answer space will be from 1 to total of all
    // check mid is a valid answer or not (helper function)
    // if mid is not a valid answer then search in right half
    // if mid is valid then store and go to left side

    // time complexity = O(Nlogm)
    // space complexity = O(1)

    static int findPages(int[] arr, int k) {
        int n = arr.length;
        int ans = -1;
        // if number of student is greter than number of books then it is impossible to
        // allocate
        // asign one book to each student
        if (k > n) {
            return -1;
        }
        // search space
        // min pages = 1 Because every book must be allocated, and we cannot have a
        // negative or zero page limit.
        // max pages = sum of all pages (if we have only 1 student)
        // int start = 1; or
        // The largest individual book has 90 pages. No student can receive that book if
        // the maximum allowed pages are less than 90.
        // So our actual search space can be: 90 to 203

        int start = 0;
        for (int pages : arr) {
            start = Math.max(start, pages);
        }
        int end = 0;
        for (int i = 0; i < n; i++) {
            end += arr[i];
        }
        System.out.println("start: " + start + " end: " + end);

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (isValid(arr, k, mid)) {
                ans = mid;
                end = mid - 1; // this is possible answer but we need more minimum so we can go left and check
            } else {
                start = mid + 1; // not possible answer thenkeep going right
            }
        }
        return ans;
    }

    // isValid(arr, 2, 150);
    // This means:
    // "Can we allocate all books among 2 students if no student is allowed to
    // receive more than 150 pages?"

    static boolean isValid(int[] arr, int k, int mid) {
        // check whether mid is valid or not
        // this is brute
        // using greedy like approach

        int studentsRequired = 1;
        int pages = 0;

        // studentsRequired -> Number of students currently needed
        // pages-> Pages currently assigned to the student we are filling
        // mid ->Maximum pages allowed per student
        // k-> Maximum number of students available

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

// so what i learnt is
// we can apply binary serach on answer space
// for that we must define a search space first
// for this particular proble it is wither 1 or largest book as start
// and sum of all is end.
// also keep checking edge cases at each step
// like every student should get book so if number of student ismore than books
// it is not possible to give at least one book to each
// then define when to store answer and
// when to go right and when to go left