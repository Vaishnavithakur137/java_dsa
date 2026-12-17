package dsa_love.binarySearchAlgo;

//lec 48
// search in 2d matrix 

//time complexity O(log(m*n))
// space complexity O(1)

//when it is seen in 1d array it is sorted array so binary search can be used on 1d array

public class b13 {
    static boolean search(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int n = rows * cols;

        // 1 d array
        int s = 0;
        int e = n - 1;

        while (s <= e) {
            int mid = s + (e - s) / 2;
            // convert mid to row and col
            int r = mid / cols;
            int c = mid % cols;
            if (matrix[r][c] == target) {
                System.out.println("found at " + r + " " + c);
                return true;
            } else if (matrix[r][c] < target) {
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] matrix = { { 1, 3, 5, 7 }, { 10, 11, 16, 20 }, { 23, 30, 34, 60 } };
        System.out.println(search(matrix, 23));
    }

}

// array 1d to 2d mapping
// [r,c] -> index = r * n + c
// index -> [r,c] = [index/n, index%n]
// n is number of columns

// e.g
// r = 0,c =0 -> 0
// r = 0,c = 1 -> 1
// r = 0,c = 2 -> 2
// r = 0,c = 3 -> 3
// r = 1,c = 0 -> 4
// r = 1,c = 1 -> 5
// r = 1,c = 2 -> 6
// r = 1,c = 3 -> 7
// r = 2,c = 0 -> 8
// r = 2,c = 1 -> 9
// r = 2,c = 2 -> 10
// r = 2,c = 3 -> 11

// e.g index in 1d = 16
// r = 16/4 = 4
// c = 16%4 = 0
// matrix[4][0] = 16