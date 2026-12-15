package dsa_love.binarySearchAlgo;

//lec 39 
//search in rotated sorted array 
//leetcode 33
// time complexity of this apparoach O(log n)
// space complexity O(1)

public class b4 {
    static int findPivotIndex(int[] nums) {
        int n = nums.length;
        int start = 0;
        int end = n - 1;
        int ans = -1;

        if (nums[start] < nums[end]) {
            return start;
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] <= nums[n - 1]) {
                // we are on l2 line
                ans = mid;
                // move to left
                end = mid - 1;
            } else {
                // move right to find the pivot
                start = mid + 1;
            }
        }
        return ans;
    }

    static int searchElement(int[] nums, int target) {
        int n = nums.length;
        int pivotIndex = findPivotIndex(nums);
        // if no pivot means array is not rotated
        if (pivotIndex == -1) {
            int ans = binarySearch(nums, 0, n - 1, target);
            return ans;
        } else {
            int startArray1 = 0;
            int endArray1 = pivotIndex - 1;
            if (target >= nums[startArray1] && target <= nums[endArray1]) {
                // search in array 1
                int ans = binarySearch(nums, startArray1, endArray1, target);
                return ans;
            }

            int startArray2 = pivotIndex;
            int endArray2 = nums.length - 1;
            if (target >= nums[startArray2] && target <= nums[endArray2]) {
                // search in array2
                int ans = binarySearch(nums, startArray2, endArray2, target);
                return ans;
            }
        }
        return -1;

    }

    static int binarySearch(int[] nums, int i, int j, int target) {
        int start = i;
        int end = j;

        while (start <= end) {
            int mid = start + ((end - start) / 2);
            if (target == nums[mid]) {
                return mid;
            } else if (target < nums[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }

        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = { 50, 60, 70, 10, 20, 30, 40 };
        int target = 50;
        int ans = searchElement(arr, target);
        System.out.println("Element found at index: " + ans);

    }

}
