package dsa_love.binarySearchAlgo;

//lec 39 
// pivot index of a sorted rotated array 
// element after which order changes 
// leetcode 153
// there will be one element after that all elements will be sorted in ascending order and beforee that also ascending order 
//e.g 50,60,70,10,20,30,40  pivot index is 3

public class b3 {
    // approach
    // let l1 = before pivot and l 2 be after pivot
    // if the last number of array is less than all numbers of l1
    // and greater than all numbers of l2
    // we want l2 ka first element
    // of arr[mid] < arr[end] it is on l2
    // store this potential answer and move to right
    // arr[mid] > arr[end] it is on l1
    // move to left to find the pivot
    // no need to check mid

    static int findPivot(int[] nums) {
        int n = nums.length;
        int start = 0;
        int end = n - 1;
        int ans = -1;

        if (nums[start] < nums[end]) {
            return nums[start];
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] <= nums[n - 1]) {
                // we are on l2 line
                // but naswer is on l1 line move to left
                end = mid - 1;
            } else {
                // it is on l1
                ans = nums[mid];
                // move right to find the pivot
                start = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        // int[] arr = { 3, 4, 5, 6, 7, 0, 1, 2 };
        int[] arr = { 50, 60, 70, 10, 20, 30, 40 };
        int pivot = findPivot(arr);
        System.out.println("Pivot element: " + pivot);

    }

}
