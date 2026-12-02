package lec17Recursion;

public class lec {
    // public static void printNumber(int n){
    //     //print from 5 to 1
    //     if(n==0)
    //     return;
    //     System.out.println(n);
    //     printNumber(n-1);
    // }

    // public static void printNumber(int n){
    //     //print from 1 to 5
    //     if(n==6){
    //         return;
    //     }
    //     System.out.println(n);
    //     printNumber(n+1);
    // }

    // public static void printSum(int i, int n, int sum){
    //     //sum of n natural numbers 
    //     if(i==n){
    //         sum +=i;
    //         System.out.println(sum);
    //         return;
    //     }

    //     sum += i;
    //     printSum(i+1, n, sum);
    // }

    // public static void factorial(int n, int fact){
    //    if (n==0){
    //     System.out.println(fact);
    //     return;
    //    }
        
    //    fact *=n;
    //    factorial( n-1, fact);
    // }

    // public static void fibonacci(int a, int b, int n){
    //     if (n==0){
    //         return;
    //     }
    //     System.out.println(a);
    //     fibonacci(b, a+b, n-1);
    // }

    // // print x^n stack height =n;
    // public static int printPower(int n,int x){
    //     if(n==0){
    //         return 1;
    //     }
    //     if (x==0){
    //         return 0;
    //     }
    //     int xn = printPower(n-1, x);
    //     x = x * xn;
    //     return x;
    // }
    
    //print power when stack height = log n
    public static int printPower(int x,int n){
        if(n==0){
            return 1;
        }
        if (x==0){
            return 0;
        }

        if (n %2 == 0){
            return printPower(x, n/2) * printPower( x, n/2);
        }else {
            return x* printPower(x, n/2) * printPower( x, n/2);
        }

    }
    public static void main(String args []){
        // //iteration 
        // for (int i=5; i>0;i--){
        //     System.out.print(i);
        // }
        System.out.println();
        // int n =1;
        // printNumber(n);

        //printSum(1,5,0 );

       // factorial( 0, 1);

       //fibonacci(0, 1, 5);

       System.out.println(printPower(2, 5));

   



        


    }
    
}
