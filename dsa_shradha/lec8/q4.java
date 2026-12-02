package lec8;

import java.util.Scanner;

public class q4 {
    public static Double getCircumference(Double r) {

        return 2 * 3.14 * r;
 
    }

     public static void main(String args[]) {

      @SuppressWarnings("resource")
    Scanner sc = new Scanner(System.in);

      Double r = sc.nextDouble();

      System.out.println(getCircumference(r));

   } 

    
}
