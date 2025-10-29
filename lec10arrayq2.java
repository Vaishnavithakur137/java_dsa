import java.util.Scanner;

public class lec10arrayq2 {
    @SuppressWarnings("resource")
    public static void main(String args[]){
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

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
  
        for(int i=0; i<numbers.length; i++) {
            if(numbers[i] < min) {
                min = numbers[i];
            }
  
            if(numbers[i] > max) {
                max = numbers[i];
            }
        }

        System.out.println("Largest number is : " + max);
        System.out.println("Smallest number is : " + min);

    }

    
}
