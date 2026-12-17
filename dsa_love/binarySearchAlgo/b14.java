package dsa_love.binarySearchAlgo;

//lec 48
// search in 2 d matrix
// with twist
// row wise sorted
// column wise sorted

// can be solved by linear search in O(n*m)

//other approach 
// an element can get higher values in right and down 
// and lower value in left and up 
// choose one pair any left-down or right-up 
// start with left-down and start right upper corner 
// or start with right-up with left bottom

// i will start with left-down and start right upper corner 
// if you want higher value (current < target) move to downwards r++
// if you want lower value (current > target) move to left c --

// time complexity O(n+m)
// space complexity O(1)

public class b14 {
    static boolean search(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;

        System.out.println("total rows and columns " + row + " " + col);
        // strating from row 0 and col end

        int r = 0;
        int c = col - 1;
        while (r < row && c >= 0) {
            if (matrix[r][c] == target) {
                System.out.println("found target at index: " + r + " " + c);
                return true;
            } else if (matrix[r][c] > target) {
                c--;
            } else {
                r++;
            }
        }
        return false;

    }

    public static void main(String[] args) {
        int[][] arr = { { 1, 4, 7, 11, 15 }, { 2, 5, 8, 12, 19 }, { 3, 6, 9, 16, 22 }, { 10, 13, 14, 17, 26 } };
        int target = 14;
        System.out.println(search(arr, target));
    }

}
