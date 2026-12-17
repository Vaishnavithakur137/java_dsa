package dsa_love.binarySearchAlgo;

//lec 44
// EKO SPOJ problem 
//given height of trees array and minimum wood u have to collect 
// u have to find the maximum height at which you cut all the trees 
// so that the minium wood is taken from trees 
// maximize height ensuring wood collected is >= m
//maximize minimum problem 

//time complexity -> O(NlogM) where M is max element in the array
//space complexity -> O(1)

public class b9 {
    static int treeCut(int[] heights, int m) {
        int n = heights.length;
        int ans = -1;

        int start = 0;
        int end = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            end = Math.max(end, heights[i]);
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (isPossible(heights, m, mid)) {
                ans = mid;
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return ans;
    }

    static boolean isPossible(int[] heights, int m, int h) {
        int sum = 0;
        for (int i = 0; i < heights.length; i++) {
            if (heights[i] > h) {
                sum += heights[i] - h;
            }
        }
        if (sum >= m) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] heights = { 20, 15, 10, 17 };
        int m = 15;
        System.out.println(treeCut(heights, m));
    }
}
