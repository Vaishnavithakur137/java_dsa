package lec5;
import java.util.Scanner;

public class q16 {
     @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
       // rhombus 
        int n = sc.nextInt();
       
        for (int i =1; i<=n; i++){
            // inner loop for space 
            for (int j=1; j <= n-i; j++){
                System.out.print(" ");
            }

            //inner loop for star
            for (int j=1; j <= n; j++){
                if(i == 1 || i==n || j == 1 || j==n ){
                   
                    System.out.print("*");
                    
                }else{
                    System.out.print(" ");
                }
            }
                System.out.println();
        }
    }
    
}
