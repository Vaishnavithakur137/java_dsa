package dsa_love.binarySearchAlgo;

//lec 46 

// search in nearly sorted array 
// in nearly sorted array if anumber should be at ith index then it may be at i-1 ,i , i+1

// time complexity = O(log n)
// space - O(1)

public class b11 {
    public static int searchInNearlySortedArray(int[] arr, int target) {
        int n = arr.length;
        int start = 0;
        int end = n - 1;
        // int mid = (start + end) / 2;

        while (start <= end) {
            int mid = start + ((end - start) / 2);
            if (target == arr[mid]) {
                return mid;
            } else if (mid - 1 >= start && target == arr[mid - 1]) {
                return mid - 1;
            } else if (mid + 1 <= end && target == arr[mid + 1]) {
                return mid + 1;
            } else if (target < arr[mid]) {
                end = mid - 2;
            } else {
                start = mid + 2;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = { 10, 30, 20, 40, 50, 60, 70, 80 };
        int target = 30;
        System.out.println(searchInNearlySortedArray(arr, target));
    }

}
