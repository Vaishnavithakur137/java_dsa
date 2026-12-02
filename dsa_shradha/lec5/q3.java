package lec5;

import java.util.Scanner;

public class q3 {
    @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
       // half pyramid 
        int n = sc.nextInt();
        // 1 star in 1st row , 2 stars in 2nd row

        for (int i =1; i<=n; i++){
            for (int j=1; j <= i; j++){
                System.out.print("*"+" ");
            }
            System.out.println();
        }
    }
}
