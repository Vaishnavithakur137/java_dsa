package dsa_love.array;

import java.util.ArrayList;
import java.util.List;

//wave print a matrix 
//leetcode 2364

public class a28 {

    // print zig zag -> first column up to down then second column down to up and so
    // on
    // if col index is even then top to bottm and when odd is bottom to up

    // time complexity = O(m*n)
    // space complexity = O(1)

    static List<Integer> wavePrint(int[][] matrix) {
        List<Integer> result = new ArrayList<>();

        int m = matrix.length;
        int n = matrix[0].length;

        // ets move column wise
        for (int col = 0; col < n; col++) {
            if ((col & 1) == 1) {
                // odd ->bottom to up
                for (int row = m - 1; row >= 0; row--) {
                    result.add(matrix[row][col]);
                }
            } else {
                // even -> top to down
                for (int row = 0; row < m; row++) {
                    result.add(matrix[row][col]);
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[][] nums = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
        System.out.println(wavePrint(nums));

    }

}
