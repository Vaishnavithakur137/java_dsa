package dsa_love.binarySearchAlgo;

import java.util.Arrays;

//lec 43 
// aggresive cows problem 
// maximize the minimum distance between any two cows
// input stalls [] positions of stalls
// output largest minimum distance between any two cows
// when cows placed at 1,8,4 min distance is 3 and it is maximum among all min distances in other cases 

//in case of maximize when not valid we keep moving left and if valif then right to maximize 

//1. define serach space 
// start = 1 (min possible dist)
// end = max_diff between any two stalls == max -min 
//time complexity O( n log d) where d = range of values (max-min)
//space complexity O(1) 

public class b8 {
    static int aggressiveCows(int[] stalls, int k) {
        Arrays.sort(stalls); // coz we need sorted this time
        int start = 0;
        int end = stalls[stalls.length - 1] - stalls[0];
        System.out.println("search space : " + start + " -> " + end);

        int ans = -1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (isPossible(stalls, k, mid)) {
                ans = mid;
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return ans;
    }

    // greedy approach to check if possible or not brute force
    static boolean isPossible(int[] stalls, int k, int minDist) {
        int cowCount = 1;
        int lastposition = 0;
        // place first cow at first position
        for (int i = 1; i < stalls.length; i++) {
            // i can place a cow at this position only if
            // the distance between previous cow and current cow is greater than equal to
            // min dist
            if (stalls[i] - stalls[lastposition] >= minDist) {
                cowCount++;
                lastposition = i;
                if (cowCount == k)
                    return true;
            }
        }
        return false;

    }

    public static void main(String[] args) {
        int stalls[] = { 1, 2, 8, 4, 9 };
        int cows = 3;
        System.out.println(aggressiveCows(stalls, cows));

    }

}
