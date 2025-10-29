package lec5;

import java.util.Scanner;

//christmas tree
public class q20 {
    public static void main(String args[]){
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        //full pyramid 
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

        for (int i =2; i<= n; i++){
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

        for (int i =3; i<=n; i++){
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

        for (int i =1; i <= n; i++){

            for (int j=1; j <= n-(n/3) ; j++){
                System.out.print(" ");
            }
            for (int j=1; j<=n/2; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i =1; i <= n; i++){

            
            for (int j=1; j<= n/3; j++){
                System.out.print("*");
            }
           
        }

        

       
    } 
}
