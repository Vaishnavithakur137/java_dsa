package lec5;
import java.util.Scanner;

public class q17 {
    @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int num = 1;
        //full pyramid 
        for (int i =0; i<=n; i++){
            // inner loop for space 
            for (int j=0; j <= n-i; j++){
                System.out.print(" ");
            }

            //inner loop for star
            for (int j=0; j <= i; j++){
                if (i==0 || j==0){
                    num =1;
                }else {
                    num = num * (i-j+1)/j;
                }
                System.out.print(num+" ");
               
            }
            System.out.println();
        }




    }
    
}

// solve by other approach also 