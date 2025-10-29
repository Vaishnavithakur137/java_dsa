package lec5;

import java.util.Scanner;

public class q11 {
    @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
       // rhombus 
        int n = sc.nextInt();
        for (int i =n; i>=1; i--){
            // inner loop for space 
            for (int j=n-i; j >= 1; j--){
                System.out.print(" ");
            }

            //inner loop for star
            for (int j=1; j <= n; j++){
                System.out.print("*"+" ");
            }
                System.out.println();
        }

        // for (int i =1; i<=n; i++){
        //     // inner loop for space 
        //     for (int j=1; j <= n-i; j++){
        //         System.out.print(" ");
        //     }

        //     //inner loop for star
        //     for (int j=1; j <= n; j++){
        //         System.out.print("*");
        //     }
        //         System.out.println();
        // }
    }
}
