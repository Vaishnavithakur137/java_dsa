package dsa_love.binarySearchAlgo;

//lec 40 
//pattern - binary search on answer 
// square root of number using binary search 
// leetcode 69

public class b5 {
    // approach
    // sq root will always lie between 0 to n/2 for given target n
    // If mid * mid > n, mid is too big. Search left.
    // If mid * mid <= n, mid is a possible answer. Save it and search right for a
    // bigger answer.

    // time complexity : O(log n)
    // space complexity : O(1)

    static int sqrt(int n) {
        int start = 1;
        int end = n / 2;
        int ans = -1;
        // to avoid integer overflow when check condition
        // use condition mid <= n / mid; instead of mid * mid <= n
        // divide by zero mid!=0 check
        if (n < 2) {
            return n;
        }
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mid > n / mid) {
                end = mid - 1;
            } else {
                ans = mid;
                start = mid + 1;
            }
        }
        return ans;
    }

    // precise sq root to decimal places
    // approach for round upto decimal places then factor = factor / 10;
    // next loop for 10 times
    // check for less than or greater than n

    static double preciseRoot(int n, int decimalPlaces) {
        double ans = sqrt(n);
        double factor = 1;
        for (int round = 1; round <= decimalPlaces; round++) {
            factor = factor / 10;
            for (int i = 1; i <= 10; i++) {
                double newAns = ans + factor;
                if (newAns * newAns == n) {
                    return newAns;
                } else if (newAns * newAns < n) {
                    ans = newAns;
                } else {
                    break;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println(sqrt(56));
        System.out.println(preciseRoot(56, 3));

    }

}
