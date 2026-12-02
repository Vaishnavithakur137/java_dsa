package lec5;

import java.util.Scanner;

public class q13 {
    @SuppressWarnings({ "resource", "unused" })
	public static void main(String args[]){
         Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
     int n=5;
     // palindromic pyramid 
     for (int i=1; i<=n; i++){
        //for spaces 
        for (int j=1; j<= n-i; j++){
            System.out.print(" ");
        }

        // for first half part 
        for(int j=i; j>=1; j--){
            System.out.print(j);
        }

        // for second half part 
        for (int j=2 ; j<=i; j++){
            System.out.print(j);
        }
        System.out.println();
    }
} 
}
