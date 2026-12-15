package dsa_love.binarySearchAlgo;

//lec 39 
// pivot index of a sorted rotated array 
// element after which order changes 
// leetcode 153
// there will be one element after that all elements will be sorted in ascending order and beforee that also ascending order 
//e.g 50,60,70,10,20,30,40  pivot index is 3

public class b3 {
    // approach
    // let l1 = before pivot
    // let l2 = after pivot
    // Every element in L1 (50, 60, 70) is greater than 40.
    // Every element in L2 (10, 20, 30, 40) is less than or equal to 40.
    // we want l2 ka first element
    // nums[mid] > nums[n-1] We are in L1 Move right
    // nums[mid] <= nums[n-1] We are in L2 Move left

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
                ans = nums[mid];
                // move to left
                end = mid - 1;
            } else {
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
