package dsa_love.recursion;

// lec 54 
// recusrion basics 
// function calling function itself
// bigger problem break down into smaller same problem.

//components of recursiom 
// 1. base case - rukna kab hai?
// 2. recursive call 
// 3. processing (calculation after the recursive call- optional)
// head recursion / tail recursion 
// tail recursion - processing is after the recursive call (no work is done after the recursive call)
// head recursion - processing is before the recursive call (work is done before the recursive call)

public class recursionBasics {
    // leetcode problem 17
    public static int factorial(int n) {
        if (n == 0) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    static int powerOfTwo(int n) {
        if (n == 0) {
            return 1;
        }
        return 2 * powerOfTwo(n - 1);
    }

    static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        int fact = factorial(5);
        System.out.println(fact);

        System.out.println(powerOfTwo(5));

        System.out.println(fibonacci(7));
    }

}
