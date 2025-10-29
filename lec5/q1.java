package lec5;

import java.util.Scanner;
// patterns lec 5 & 6 
public class q1 {
    /**
     * @param args
     */
    @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
// solid rectangle 
        int n = sc.nextInt(); // rows
        int m = sc.nextInt(); // columns

        for (int i =1; i <= n; i++){
            for (int j=1; j<=m; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
