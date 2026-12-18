package dsa_love.recursion;

//lec 56
//climbing stairs problem

public class r1 {
    // n= 4
    // climbing stairs can be done in 5 ways:-
    // 1. (1,1,1,1)
    // 2. (1,1,2)
    // 3. (1,2,1)
    // 4. (2,1,1)
    // 5. (2,2)

    // no of ways to reach nth stairs = no of ways to reach (n-1)th stair + no of
    // ways to reach (n-2)th stair
    // T(n) = climbStairs(n-1) + climbStairs(n-2)

    // time limit exceeded problem will arise
    // but dont worry we will fix it using memoization dp

    // time complexity = O(2^n)
    // space complexity = O(n)

    static int climbStairs(int n) {
        if (n == 1)
            return 1;
        if (n == 2)
            return 2;

        return climbStairs(n - 1) + climbStairs(n - 2);

    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println(climbStairs(n));
    }

}
