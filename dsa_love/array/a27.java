package dsa_love.array;

import java.util.ArrayList;
import java.util.List;

//lec 33
// print sum of each row in a 2D array 
//leetcode 1672 - richest customer wealth
//time =O(n*m)
//space =O(m)

// prit sum of each column in 2 d array 
//leetcode 1380 -lucky numbers in a matrix
//time =O(n*m)
//space=O(m)

public class a27 {

    static List<Integer> rowSum(int[][] nums) {
        List<Integer> result = new ArrayList<>();

        int m = nums.length; // rows
        int n = nums[0].length; // columns

        // row tarversal
        for (int i = 0; i < m; i++) {
            int sum = 0;
            for (int j = 0; j < n; j++) {
                sum += nums[i][j];
            }
            result.add(sum);
        }
        return result;

    }

    static List<Integer> colSum(int[][] nums) {
        List<Integer> result = new ArrayList<>();

        int m = nums.length; // rows
        int n = nums[0].length; // columns

        // coloumn tarversal
        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = 0; j < m; j++) {
                sum += nums[j][i];
            }
            result.add(sum);
        }
        return result;

    }

    public static void main(String[] args) {
        int[][] arr = { { 1, 2, 1 }, { 1, 5, 1 }, { 1, 8, 1 } };
        List<Integer> result = rowSum(arr);
        System.out.println(result);

        List<Integer> result2 = colSum(arr);
        System.out.println(result2);

    }

}
