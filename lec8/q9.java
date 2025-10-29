package lec8;

import java.util.Scanner;

public class q9 {
    @SuppressWarnings("resource")
    public static void main(String args[]){
        System.out.println("enter two numbers");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        
        int i ;

        if(a<b){
           i = a;
        }else{ 
           i =b;
        }

        
        System.out.println("smaller number is "+ i);

        for (int j = i; j > 1; j--){
           
            if (a % j == 0 && b % j == 0){
                System.out.println(j);
                break;
            }else {
            }
        }

           
    }

    
    
}
