package dsa_love.array;

import java.util.Scanner;

//Lec 13 - array fundamentals 

// array is a container where we can save data of same type 
//array uses continous memory for storage

public class array {

    public static void main(String[] args) {

        // 1D arrays

        // decalration
        int arr[];
        // allocation
        arr = new int[5];
        // initialisation
        int brr[] = { 10, 2, 3, 4, 5 }; // size can be given at runtime too

        // or int[] arr = new int[5]; // 5 cells

        // accesing elemnts of array
        System.out.println("first elemet " + brr[0]);

        // size of array
        int n = arr.length;
        System.out.println("size of array " + n);

        // range based for loop
        System.out.println("all elemnts are ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(brr[i] + "  ");
        }

        // //input taken
        // Scanner sc = new Scanner(System.in);

        // System.out.println("enter 5 elements ");
        // for (int i = 0; i < arr.length; i++) {
        // arr[i] = sc.nextInt();
        // }

        // // range based for loop
        // System.out.println("all elemnts are ");
        // for (int i = 0; i < arr.length; i++) {
        // System.out.print(arr[i] + " ");
        // }

        // sum of all elements
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += brr[i];
        }
        System.out.println();
        System.out.println("sum is " + sum);

        // multiply all terms
        int product = 1;
        for (int i = 0; i < n; i++) {
            product *= brr[i];
        }
        System.out.println("product is " + product);

        // multiply each element by 2
        for (int i = 0; i < n; i++) {
            brr[i] = 2 * brr[i];
        }

        System.out.println("multiplied by 2 ");
        for (int i = 0; i < n; i++) {
            System.out.print(brr[i] + " ");
        }

        // max in array
        int max = 0;
        for (int i = 0; i < n; i++) {
            if (max < brr[i]) {
                max = brr[i];
            }
        }
        System.out.println();
        System.out.println("max is " + max);

        // 2D arrays
        // memory is allocated in linear manner ( row wise ) //row1 complete then row 2
        // complete etc

        // declaration & allocation
        int crr[][] = new int[3][2]; // 3 rows and 2 columns

        // initialisation
        int drr[][] = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

        // accesing elements
        System.out.println("first row and second column " + drr[0][1]);
        System.out.println("third row and second column " + drr[2][1]);

        // size of 2d array
        System.out.println("number of rows  " + crr.length);
        System.out.println("size of each row or number of cloumns " + crr[0].length);

        // range based for loop
        System.out.println("all elemnts are ");
        for (int i = 0; i < drr.length; i++) {
            for (int j = 0; j < drr[i].length; j++) {
                System.out.print(drr[i][j] + " ");
            }
            System.out.println();
        }

        // // input for 2d array
        // System.out.println("enter elements for 2d array");
        // Scanner sc = new Scanner(System.in);
        // int[][] err = new int[2][3];
        // for (int i = 0; i < 2; i++) {
        // for (int j = 0; j < 3; j++) {
        // err[i][j] = sc.nextInt();
        // }
        // }
        // System.out.println("all elemnts are ");
        // for (int i = 0; i < 2; i++) {
        // for (int j = 0; j < 3; j++) {
        // System.out.print(err[i][j] + " ");
        // }
        // System.out.println();
        // }

        // sum of each row
        int[] rowSum = new int[drr.length];
        for (int i = 0; i < drr.length; i++) {
            for (int j = 0; j < drr[i].length; j++) {
                rowSum[i] += drr[i][j];
            }
        }
        for (int i = 0; i < drr.length; i++) {
            System.out.println("sum of row " + i + " " + rowSum[i]);
        }
        // total sum
        int totalSum = 0;
        for (int i = 0; i < drr.length; i++) {
            totalSum += rowSum[i];
        }
        System.out.println("total sum " + totalSum);

        // max value in 2d array
        int maxValue = 0;
        for (int i = 0; i < drr.length; i++) {
            for (int j = 0; j < drr[i].length; j++) {
                if (maxValue < drr[i][j]) {
                    maxValue = drr[i][j];
                }
            }
        }
        System.out.println("max value is " + maxValue);

    }

}
