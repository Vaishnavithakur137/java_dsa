import java.util.Scanner;
// transpose of matrix
public class lec11_2darray_q2 {
     @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array row * column");
        int row = sc.nextInt();
        int col = sc.nextInt();

        // 2 d array
        int [][] numbers = new int[row][col];

        // input numbers 
        System.out.println("input numbers  ");
        for ( int i =0 ; i < row; i++){
            for (int j =0; j< col; j++){
                numbers[i][j] = sc.nextInt();
            }

        }

        // printing array 
        System.out.println("printing array ");
        for ( int i =0 ; i < row; i++){
            for (int j =0; j< col; j++){
                System.out.print( numbers[i][j]+" ");
                
            }
            System.out.println();

        }

        // transpose 
        System.out.println("printing transpose ");
        for (int j =0; j< col; j++){
            for ( int i =0 ; i < row; i++){
                System.out.print(numbers[i][j]+" ");
            }
            System.out.println();
        }
    }
    
}
