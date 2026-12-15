package dsa_love.binarySearchAlgo;

//lec 42 
//painters partition problem 
//leetcode 1188 
public class b7 {
    // 1. find answer space that will be largest of single board length which is 40
    // 2. largest of all board is sum of all board length =100
    // so range is from 40 to 100
    // 3.apply binary serach on the range if mid is valid means that is possible
    // answer store it and then move to left
    // if mid is not valid then move to right
    // 4. check how it is checked valid or not right its greedy approach

    // here we want to minimize so if we got valid we keep moving to left to get
    // lower answer
    // in case of maximize when not valid we keep moving left and if valif then
    // right to maximize

    // time = o(N log(sum))
    // space = o(1)
    static int paintersPartition(int[] boards, int k) {
        int start = 0;
        for (int i = 0; i < boards.length; i++) {
            start = Math.max(start, boards[i]);
        }
        int end = 0;
        for (int i = 0; i < boards.length; i++) {
            end += boards[i];
        }

        if (boards.length < k)
            return -1;

        int ans = -1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (isValid(boards, k, mid)) {
                // store and left
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return ans;
    }

    static boolean isValid(int[] boards, int k, int maxTime) {
        int n = boards.length;
        int paintersRequired = 1; // current painters
        int currentSum = 0; // sum of time given to current painter
        // start loop and give each board one by one to one painter
        for (int i = 0; i < n; i++) {
            if (currentSum + boards[i] <= maxTime) {
                // this can be assigned to painter 1
                currentSum = currentSum + boards[i];
            } else {
                // then give it to new painter
                paintersRequired++;
                if (paintersRequired > k || boards[i] > maxTime) {
                    return false;
                } else {
                    currentSum = 0;// reset sum
                    currentSum = currentSum + boards[i];
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        // int boards[] = { 10, 20, 30, 40 };
        int boards[] = { 5, 10, 30, 20, 15 };
        int k = 3;
        System.out.println(paintersPartition(boards, k));
    }
}
