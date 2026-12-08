package dsa_love.array;

import java.util.ArrayList;
import java.util.List;

// lec 34
//spiral print matrix 
//leetcode 54

public class a31 {
    static List<Integer> spiralPrint(int[][] matrix) {
        // approach
        // print left to right then top to bottom
        // then right to left then bottom to top
        // we will use 4 pointer top
        // time complexity = O(N*M)
        // space complexity = O(1)

        int m = matrix.length;
        int n = matrix[0].length;
        int startRow = 0;
        int startCol = 0;
        int endRow = m - 1;
        int endCol = n - 1;
        List<Integer> list = new ArrayList<>();

        // loop chalao tab tak jab tak
        // start row < = end row
        // start col <= end col

        while (startRow <= endRow && startCol <= endCol) {

            // print left to right & row start ++
            // startcol to end col print
            for (int i = startCol; i <= endCol; i++) {
                list.add(matrix[startRow][i]);
            }
            startRow++;
            // print top to bottom & colEnd --
            // start row to end row print
            for (int i = startRow; i <= endRow; i++) {
                list.add(matrix[i][endCol]);
            }
            endCol--;

            // print right to left & rowEnd --
            // endcol to startcol print
            if (startRow <= endRow) {
                for (int i = endCol; i >= startCol; i--) {
                    list.add(matrix[endRow][i]);
                }
                endRow--;
            }

            // print bottom to top & colStart ++
            // end row to start row print
            if (startCol <= endCol) {
                for (int i = endRow; i >= startRow; i--) {
                    list.add(matrix[i][startCol]);
                }
                startCol++;
            }

        }
        return list;
    }

    public static void main(String[] args) {
        int[][] matrix = {
                { 1, 2, 3, 10 },
                { 4, 5, 6, 11 },
                { 7, 8, 9, 12 }
        };

        List<Integer> list = spiralPrint(matrix);
        System.out.println(list);

    }

}
