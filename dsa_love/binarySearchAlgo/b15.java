package dsa_love.binarySearchAlgo;

//lec 49 
// row with maximum 1's
// each row is of 0's and 1's 
// each row is sorted in ascending order 
// find the row with maximum 1's
// if multiple return first 
// if no 1's are present then return -1

//brute force 
//linear serach 
// time complexity O(n * m)
// space complexity O(1)

//binary search approach 
// can be solved in O(n * logm) using binary serach in each row
//find first occurance of 1 in each row
// total column - first ocuurence = freq of 1 

public class b15 {
    static int getFirstOcuurence(int[][] arr, int rowIndex) {
        int totalRow = arr.length;
        int totalCol = arr[0].length;
        // handling all zero case
        // check last element
        if (arr[rowIndex][totalCol - 1] == 0) {
            return totalCol;
        } else {
            int s = 0;
            int e = totalCol - 1;
            int ans = -1;
            while (s <= e) {
                int mid = s + (e - s) / 2;
                if (arr[rowIndex][mid] == 1) {
                    ans = mid;
                    e = mid - 1;
                } else {
                    s = mid + 1;
                }
            }
            return ans;
        }

    }

    static int rowWithMaxOnes(int[][] matrix) {
        int totalRows = matrix.length;
        int totalCols = matrix[0].length;

        int maxOnes = -1;
        int rowIndex = -1;

        for (int i = 0; i < totalRows; i++) {
            int firstIndex = getFirstOcuurence(matrix, i);
            int freq = totalCols - firstIndex;
            if (freq != 0 && freq > maxOnes) {
                maxOnes = freq;
                rowIndex = i;
            }
        }
        return rowIndex;

    }

    public static void main(String[] args) {
        int[][] arr = {
                { 0, 0, 0, 1 },
                { 0, 1, 1, 1 },
                { 0, 0, 1, 1 },
                { 0, 0, 0, 0 }
        };
        System.out.println(rowWithMaxOnes(arr));

    }

}
