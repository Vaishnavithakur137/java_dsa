package lec5;

import java.util.Scanner;

public class q7 {
    @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
       //inverted half pyramid with number 
        int n = sc.nextInt();
        // 4 star in 1st row , 3 stars in 2nd row

        for (int i =n; i>=1; i--){
            for (int j=1; j <= i; j++){
                System.out.print(j);
            }
            System.out.println();
        }

        
    }
    
}
