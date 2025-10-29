package lec5;

import java.util.Scanner;

public class q14 {
    @SuppressWarnings("resource")
    public static void main(String args[]){
    // Diamond pattern 
     Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // // full pyramid upper half 
        // for (int i =1; i<=n; i++){
        //     // inner loop for space 
        //     for (int j=1; j <= n-i; j++){
        //         System.out.print(" ");
        //     }

        //     //inner loop for star
        //     for (int j=1; j <= i; j++){
        //         System.out.print("*"+ " ");
        //     }
        //     System.out.println();
        // }
        // // full pyramid lower half 
        // for (int i =n-1; i>=1; i--){
        //     // inner loop for space 
        //     for (int j=n-i; j >= 1; j--){
        //         System.out.print(" ");
        //     }

        //     //inner loop for star
        //     for (int j=1; j <= i; j++){
        //         System.out.print("*"+ " ");
        //     }
        //     System.out.println();
    
    
        // }

        // pyramid upper half 
        for (int i =1; i<=n; i++){
            // inner loop for space 
            for (int j=1; j <= n-i; j++){
                System.out.print(" ");
            }

            //inner loop for star
            for (int j=1; j <= 2*i - 1; j++){
                System.out.print("*");
            }
            System.out.println();
        }  


        // pyramid lower half 
        for (int i =n; i>=1; i--){
            // inner loop for space 
            for (int j=n-i; j >= 1; j--){
                System.out.print(" ");
            }

            //inner loop for star
            for (int j=1; j <= 2*i - 1; j++){
                System.out.print("*");
            }
            System.out.println();
        }





    }
}
