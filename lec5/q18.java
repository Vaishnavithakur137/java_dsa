package lec5;

import java.util.Scanner;

public class q18 {
     @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
       // half pyramid 
        int n = sc.nextInt();
        char currentChar = 'A';
       
        // 1 star in 1st row , 2 stars in 2nd row

        for (int i =1; i<=n; i++){
            for (int j=1; j <= i; j++){
                System.out.print(currentChar+" ");
                currentChar++;
               
            }
            System.out.println();
        }

        for (int i =n-1; i>=1; i--){
            for (int j=1; j <= i; j++){
                System.out.print(currentChar+" ");
                currentChar++;
               
            }
            System.out.println();
        }
    }
    
}
