package lec8;

import java.util.Scanner;

public class q8 {
    public static int getPower(int x, int n){
        int num = 1;
        for(int i=1; i<=n; i++){
            num = num * x;
        }
        return num;

    }

    public static void main(String args[]) {
       System.out.println("Enter x");
       @SuppressWarnings("resource")
       Scanner sc = new Scanner(System.in);
       int x = sc.nextInt();
       System.out.println("Enter n");
       int n = sc.nextInt();
       System.out.println("the answer is");
       System.out.println(getPower(x, n));
    } 
}
