package dsa_love.recursion;

// lec 54 & 55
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
    // time complexity == number of recursive calls * work done in each call
    // space complexity == space taken by stack = number of recursive calls
    // for printHello(5) time complexity is O(6) because 6 recursive calls are made
    // and work done in each call is O(1) so O(6) * O(1) = O(6)
    // space complexity is O(6) because 6 recursive calls are made
    // for n --> n+1 recursive calls
    // time complexity = O(n+1) = O(n)
    // space complexity = O(n+1) = O(n)

    static void printHello(int n) {
        if (n == 0) {
            return;
        }
        System.out.println("hello");
        printHello(n - 1);
    }

    // leetcode problem 17
    // method to find time complexity
    // T(n) = k1+k2+ T(n-1)
    // T(n-1) = k1+k2+ T(n-2)
    // T(n-2) = k1+k2+ T(n-3)
    // ....
    // T(0) = k3
    // T(n) = k1+k2+k1+k2+ k1+k2+ ... + k1+k2 + k3
    // T(n) = n(k1+k2) + k3
    // T(n) = O(n)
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

    // T(n)= k+ T(n-1) + T(n-2)
    // T(n-1) = k+ T(n-2) + T(n-3)
    // T(n-2) = k+ T(n-3) + T(n-4)
    // ....
    // T(0) = k
    // T(1) = k
    // T(n) = 2^n

    // create recursive tree for fibonacci(4)
    // fib(4)
    // / \
    // fib(3) fib(2)
    // / \ / \
    // fib(2) fib(1) fib(1) fib(0)
    // / \
    // fib(1) fib(0)
    // 1+2+4....+ 2^n = 2^n - 1
    // time complexity = O(2^n - 1) = O(2^n)
    // space complexity = O(n)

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

        printHello(5);
    }

}
