package lec5;

import java.util.Scanner;

public class q6 {
    @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
       // half pyramid with number 
        int n = sc.nextInt();
        int letter = 65; // ascii value of A is 65

       // char alpha = 'A';
        // 1 to 1 star in 1st row ,1 to 2 stars in 2nd row

        for (int i =1; i<=n; i++){
            for (int j=1; j <= i; j++){
                System.out.print((char)letter +" ");
                //alpha++;
                letter ++;
            }
            System.out.println();
        }
    }
    
}
