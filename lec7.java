import java.util.*;

public class lec7 {
    //function to print name 
    public static void printMyName(String name){
        System.out.println(name);
        return;
    }
    
    //function to add two numbers 
    public static int addTwoNumbers(int num1, int num2){
        int sum = num1 + num2;
        return sum;
    }

    // function to multiply two numbers 
    public static int multiplyTwoNumbers(int a, int b){
       return a*b;
    }

    // function to calulate factorial (recursive method tc=O(n); sc = O(n))
    public static int calculateFactorial(int n){
        if (n == 0)
           return 1;
        return n * calculateFactorial(n-1);
    }

    // iterative method to calculate factorial (tc = O(n); sc=O(1))

    public static void printFactorial(int n){
        int factorial =1;
        if (n <0){
            System.out.println("invalid number");
            return;
        }

        for (int i=n; i>=1; i--){
            factorial = factorial * i;
        }
        System.out.println(factorial);
        return;
    } 

    // // check prime 
    // public static boolean checkPrime(int n){
    //     if (n <= 1){
    //         return false;
    //     } 

    //     for (int i =2; i <= n/2){
    //         if (n % i == 0)
    //             return false;
    //         return true; 
    //     }
    //     return false;
    // }

    // even ot not 
    public static boolean evenCheck(int n){
        if(n % 2 == 0){
            return true;
        }
        return false;
    }

    // print table of a number 
    public static void printTable(int n){
        for (int i=1; i<=12; i++){
            System.out.println(n*i);
        }
    }

    

    @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in); 

        // String name = sc.nextLine();
        // printMyName(name);
         
        //    int num1 = sc.nextInt();
        //    int num2 = sc.nextInt();
        //    // int sum = addTwoNumbers(num1, num2);
        //    // System.out.println(sum);

        //    System.out.println(addTwoNumbers(num1, num2));
        
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // System.out.println(multiplyTwoNumbers(a, b));

        int n = sc.nextInt();  
       // System.out.println(calculateFactorial(n));
        //printFactorial(n);

        // if(checkPrime(n)== false){
        //     System.out.println("not prime");
        // }else{
        //     System.out.println("prime");
        // }

        // if(evenCheck(n)== true){
        //     System.out.println("even");
        // }else{
        //     System.out.println("odd");
        // }
        
        printTable(n);

        
    }
}
        
