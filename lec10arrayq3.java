import java.util.Scanner;

public class lec10arrayq3 {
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

        boolean isAscending = true;

        for (int i =0; i < numbers.length -1; i++){
            if(numbers[i]> numbers[i+1]){
                isAscending = false;
            }
        }

        if(isAscending){
            System.out.println("array is sorted in ascending order");
        }else{
            System.out.println("array is not sorted in ascendig order ");
        }
    }
}
