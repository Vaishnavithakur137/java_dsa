import java.util.Scanner;
public class lec11 {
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

        // input number to search 
        System.out.println("enter number to search");
        int x = sc.nextInt();

        // search for a number 
        for (int i =0; i< row ; i++){
            for (int j=0; j< col; j++){
                if (numbers[i][j] == x){
                    System.out.println("position of number");
                    System.out.println(i+"*"+j);
                    
                }
            }
        }
       


        

    }
    
}
