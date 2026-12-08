package dsa_love.array;

//lec 34 

// rotate image clockwise 90 degree 
// leetcode 48 

public class a30 {

    // approach : step 1 transpose
    // transpose by swapping
    // upper traingular or lower triangular swapping
    // step 2 : row reverse
    // time complexity : O(N^2)
    // space complexity : O(1)
    // in place swap

    static int[][] rotate(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        for (int k = 0; k < n; k++) {
            int first = 0;
            int last = n - 1;
            while (first < last) {
                int temp = matrix[k][first];
                matrix[k][first] = matrix[k][last];
                matrix[k][last] = temp;

                first++;
                last--;
            }
        }

        return matrix;

    }

    public static void main(String[] args) {
        int[][] matrix = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        int[][] arr = rotate(matrix);

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

    }

}
