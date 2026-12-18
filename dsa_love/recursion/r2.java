package dsa_love.recursion;

//lec 57 
// basic recusrion problems 

public class r2 {
    // 1. print name n times
    // time complexity = O(n)
    // space complexity = O(n)

    static void printMyName(int n) {
        if (n == 0) {
            return;
        }
        System.out.println("vaishnavi ");
        printMyName(n - 1);
    }

    // 2. print 1 to N using recusrion
    // time complexity = O(n)
    // space complexity = O(n)

    static void printNTo1(int n) {
        if (n == 0) {
            return;
        }
        System.out.println(n);
        printNTo1(n - 1);
    }

    static void print1ToN(int n, int count) {
        if (count > n) {
            return;
        }
        System.out.println(count);
        print1ToN(n, count + 1);
    }

    // 3. print array using recursion
    static void printArr(int[] arr, int index) {
        if (index == arr.length) {
            return;
        }
        System.out.println(arr[index]);
        printArr(arr, index + 1);
    }

    // max element using recursion
    static void findMax(int[] arr, int index, int max) {
        if (index >= arr.length) {
            System.out.println(max);
            return;
        }
        if (arr[index] > max) {
            max = arr[index];
        }
        findMax(arr, index + 1, max);
    }

    // min element
    static void findMin(int[] arr, int index, int min) {
        if (index >= arr.length) {
            System.out.println(min);
            return;
        }
        if (arr[index] < min) {
            min = arr[index];
        }
        findMin(arr, index + 1, min);
    }

    // search element in array
    static int findTarget(int[] arr, int index, int target) {
        if (index >= arr.length) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return findTarget(arr, index + 1, target);
    }

    // count elemnts in array
    static int countOcuurence(int[] arr, int index, int target, int count) {
        if (index >= arr.length) {
            return count;
        }
        if (arr[index] == target) {
            count++;
        }
        return countOcuurence(arr, index + 1, target, count);

    }

    // 3. print digits of a number
    static void printDigits(int n) {
        if (n == 0) {
            return;
        }
        printDigits(n / 10);
        System.out.println(n % 10);

    }

    public static void main(String[] args) {
        printMyName(5);
        printNTo1(5);
        System.out.println();
        print1ToN(5, 1);
        System.out.println();
        int[] arr = { 1, 2, 3, 4, 5, 3, 3 };
        printArr(arr, 0);
        System.out.println();
        findMax(arr, 0, Integer.MIN_VALUE);
        findMin(arr, 0, Integer.MAX_VALUE);
        System.out.println();
        System.out.println(findTarget(arr, 0, 3));
        System.out.println(findTarget(arr, 0, 6));
        System.out.println();
        System.out.println(countOcuurence(arr, 0, 3, 0));
        System.out.println();
        printDigits(12345);

    }

}
