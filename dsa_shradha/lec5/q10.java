package lec5;

import java.util.Scanner;

public class q10 {
   
    @SuppressWarnings("resource")
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // butterfly pattern 
        // upper part 

        for(int i=1; i<=n; i++){
            //for first half stars 
            for (int j=1; j<=i; j++){
                System.out.print("*");
            }

            // for spaces 
            for (int j=1; j<=2* (n-i); j++){
                System.out.print(" ");
            }

            // for stars 
            for (int j=1; j<=i; j++){
                System.out.print("*");
            }

            System.out.println();
        }

        // lower part
        for(int i=n; i>=1; i--){
            //for first half stars 
            for (int j=i; j>=1; j--){
                System.out.print("*");
            }

            // for spaces 
            for (int j=1; j<=2* (n-i); j++){
                System.out.print(" ");
            }

            // for stars 
            for (int j=i; j>=1; j--){
                System.out.print("*");
            }

            System.out.println();
        }

         

    
    }
}
