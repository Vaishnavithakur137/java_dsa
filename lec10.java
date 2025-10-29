import java.util.Scanner;

public class lec10 {
    @SuppressWarnings("resource")
    public static void main(String args[]){
        // //int[] marks = new int[3];
        // //int marks[] = new int[3];
        // int marks[] = {97,95,92};
        // // marks[0] = 97;
        // // marks[1] = 95;
        // // marks[2] = 92;
        // //System.out.println(marks[1]);

        // for (int i=0; i<3;i++){
        //     System.out.println(marks[i]);
        // }

       
        
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array");
        // input size 
        int size = sc.nextInt();
        // array declaration 
        int numbers[] = new int[size];

        // input numbers 
        System.out.println("enter numbers");
        for(int i=0; i< size; i++){
            numbers[i] = sc.nextInt();
        }

        // number to search 
        System.out.println("enter number to search");
        int x = sc.nextInt();

        //search for x 
        for (int i=0; i< numbers.length; i++){
             // numbers.length == size of array 
            if(numbers[i] == x){
                System.out.println("x found at index "+ i);
            }else {
               
            }
        }
        
        // // print whole array 
        // System.out.println("printing array");
        // for (int i=0; i< size; i++){
        //     System.out.println(numbers[i]);
        // }


    }
    
}
