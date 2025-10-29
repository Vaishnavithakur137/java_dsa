package lec5;

import java.util.Scanner;

public class q5 {
    @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
       // half pyramid rotated by 180 degree
        int n = sc.nextInt();
        // 1 star in 1st row , 2 stars in 2nd row

        for (int i =1; i<=n; i++){
            // inner loop for space 
            for (int j=1; j <= n-i; j++){
                System.out.print(" ");
            }

            //inner loop for star
            for (int j=1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }


        // // inverted + rotated 
        // for (int i =n; i>=1; i--){
        //     // inner loop for space 
        //     for (int j=n-i; j >= 1; j--){
        //         System.out.print(" ");
        //     }

        //     //inner loop for star
        //     for (int j=1; j <= i; j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }
    }
    
}
