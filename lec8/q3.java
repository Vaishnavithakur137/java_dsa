package lec8;
import java.util.*;

public class q3 {
    public static int greaterOfTwo(int a, int b){
        if (a>b){
            return a;
        }else {
            return b;
        }
    }
    @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.print(greaterOfTwo(a, b));
    }  
    
}
