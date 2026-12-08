package dsa_love.binarySearchAlgo;

//lec 36 
// binary search 
// data should be in monotonic order 
// random access should be possible 
// it is divide and conquer algorithm 
// time complexity (O(log n)) 
// space complexity (O(1)) 
//leetcode 704

public class binarySearchAlgo {
    public static int binarySearchAlgorithm(int[] arr, int target) {
        int n = arr.length;
        int start = 0;
        int end = n - 1;
        // int mid = (start + end) / 2;
        int mid = start + ((end - start) / 2);

        while (start <= end) {
            if (target == arr[mid]) {
                return mid;
            } else if (target < arr[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
            mid = start + ((end - start) / 2);
        }
        return -1;

    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int target = 5;
        int result = binarySearchAlgorithm(arr, target);
        if (result == -1) {
            System.out.println("Element is not present in the array");
        } else {
            System.out.println("Element is present at index " + result);
        }
    }

}
