import java.util.Scanner;
public class lec4 {
    @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        // loops 
        
        // // for loop 
        // for (int i =0; i <= 10; i=i+1){
        // System.out.println("I can , I should , I will.");
        // }

    //    // print 1 to 10
    //     for (int i = 0; i <= 10; i++){
    //         System.out.print(i);   //print in same line without space
    //         System.out.println(i); // print in next line 
    //         System.out.print(i+" ");   // print in same line with space 
    //     }
     
        // // while loop 
        // int i = 12;
        // while(i < 14 ){
        //     System.out.println(i);
        //     i++;       // i=i+1 => i++
        // }
        
        // // do while 
        // int i = 12;
        // do{
        //     System.out.println(i);
        //     i++;
        // } while(i < 11);

        // // print sum of n natural numbers
        // int sum =0;
        // int n = sc.nextInt();
        // for ( int i =1; i <= n; i++){
        //    sum = sum + i;
        //   // System.out.println(sum);
        // }
        // System.out.println(sum);

        // print table of a number
        
        int n = sc.nextInt();
        for (int i=1; i<=12; i++){
            System.out.println(n*i);
        }

        // // print even numbers till n
        // int n = sc.nextInt();
        // for (int i=0; i <= n; i++){
        //     if(i % 2 == 0){
        //         System.out.println(i);
        //     }else {
                
        //     }
        // }
        
        // // check
        // for(; ;) {

        //     System.out.println("Apna College");

        // }
        

        // // question
        // int input;
        // do {
 
        //     int marks = sc.nextInt();
 
        //     if(marks >= 90 && marks <= 100) {
 
        //         System.out.println("This is Good");
 
        //     } else if(marks >= 60 && marks <= 89) {
 
        //         System.out.println("This is also Good");
 
        //     } else if(marks >= 0 && marks <= 59) {
 
        //         System.out.println("This is Good as well");
 
        //     } else {
 
        //         System.out.println("Invalid");
 
        //     }
 
 
        //     System.out.println("Want to continue ? (yes(1) or no(0))");
 
        //     input = sc.nextInt();
 
      
 
        // } while(input == 1);

    //     // check if prime or not 
    //     int n = sc.nextInt();
    //     boolean isPrime = true;

    //    for(int i=2; i<=n/2; i++) {

    //        if(n % i == 0) {

    //            isPrime = false;

    //            break;

    //        }

    //    }


    //    if(isPrime) {

    //        if(n == 1) {

    //            System.out.println("This is neither prime not composite");

    //        } else {

    //            System.out.println("This is a prime number");

    //        }

    //    } else {

    //        System.out.println("This is not a prime number");

    //    }


    }
    
}

