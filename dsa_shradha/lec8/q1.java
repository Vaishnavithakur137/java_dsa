package lec8;
import java.util.*;


public class q1 {
    // function for average 
    public static int calculateAverage(int a, int b, int c){
        int average = (a + b + c)/3;
        return average;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        //System.out.print("value of n:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        System.out.println(calculateAverage(a, b, c));



sc.close();
    }

    
}
