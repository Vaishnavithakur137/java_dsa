package dsa_love.binarySearchAlgo;

//lec 50 
// unbounded search using binary search 
// infinite lenght array 
// also called as exponential search / doubling seach / galloping search 
// problem - assume array is sorted and has infinite length and you can access any index 
//  we will find index of target element 
// if not present return -1

// exponential search gives you start and end and we can then apply binary serach in that range 

//approach 
// 1. check karo arr[0]
// if arr[0] = target then return 0;
//2. set i =1;
//3. if arr[i] < target keep on increasing i with i*2
//4. once arr[i] > target then we know target is in range of i/2 and i 
//5. apply binary search in that range

//time complexity : O(log n + logn) = O(log(n))  --> n is number of jumps taken to find the range
//space complexity : O(1) // no extra space required 

public class b16 {
    static int search(InfiniteArray arr, int target) {
        // first figure out the range
        // set start = 0, end = 1
        if (arr.get(0) == target) {
            return 0;
        }
        int i = 1;
        int start = 0;
        int end = 0;
        while (arr.get(i) <= target) {
            i = i * 2;
        }
        // target is between i/2 and i
        start = i / 2;
        end = i;

        while (start <= end) {
            int mid = start + ((end - start) / 2);
            if (target == arr.get(mid)) {
                return mid;
            } else if (target < arr.get(mid)) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;

    }

    public static void main(String[] args) {
        int[] data = { 10, 20, 40, 60, 80, 100, 120, 130, 150, 200 };
        int target = 130;
        System.out.println(search(new InfiniteArray(data), target));
    }

}

class InfiniteArray {
    private int arr[];

    public InfiniteArray(int arr[]) {
        this.arr = arr;
    }

    public int get(int index) {
        if (index >= arr.length) {
            return Integer.MAX_VALUE;
        }
        return arr[index];
    }
}
