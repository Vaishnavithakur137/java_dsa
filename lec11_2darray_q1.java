import java.util.Scanner;

public class lec11_2darray_q1 {
    @SuppressWarnings("resource")
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array row * column");
        int r = sc.nextInt();
        int c = sc.nextInt();

        // 2 d array
        int [][] numbers = new int[r][c];


        // input numbers 
        System.out.println("input numbers  ");
        for ( int i =0 ; i < r; i++){
            for (int j =0; j< c; j++){
                numbers[i][j] = sc.nextInt();
            }

        }

        // create 1 d array to store input
         int [] inputArray = new int[r*c];
         int index = 0;
         for ( int i =0 ; i < r; i++){
            for (int j =0; j< c; j++){
         if(index < inputArray.length){
            inputArray[index] = numbers[i][j];
            index++;
            }else{     
            }
        }
    }
       System.out.println("printing input array as 1 d");
       for (int k=0; k<= inputArray.length - 1; k++){
        System.out.print(inputArray[k]+" ");
        }
        System.out.println();

         // printing array 
         System.out.println("printing array as it is 2 d ");
         for ( int i =0 ; i < r; i++){
            for (int j =0; j< c; j++){
                System.out.print( numbers[i][j]+" ");
                 
            }
            System.out.println();
 
        }

        // create 1 d array to store output
        int[] spiralOrderArray = new int[r * c];
        int in = 0;
        // System.out.println("Length of spiralOrderArray: " + spiralOrderArray.length);
        // System.out.println("Value of 'in': " + in);

    


        // print a 2d matrix as spiral order 
        int [][] matrixSpiral = new int [r][c];
        //System.out.println( matrixSpiral.length + " " +matrixSpiral[0].length);
 

        // spiral order 
        System.out.println("printing spiral order ");
        int row_start = 0;
        int col_start = 0;
        int row_end = r-1;
        int col_end = c-1;
        //int n =0;
        //int m = 0;

        
        while(row_start <= row_end && col_start<= col_end && in < spiralOrderArray.length){
        // col start to col end in row start
        for(int col = col_start; col <= col_end; col++){
    //         for (int i = 0; i < r; i++) {
    //             for (int j = 0; j < c; j++) {
    //         if(i< matrixSpiral.length && j< matrixSpiral[0].length){
    //         matrixSpiral [row_start][col] = inputArray[i * c + j];
            
    //         }
    //     }
    // }
            // if(row_start < matrixSpiral.length && col < matrixSpiral[0].length && in <12){
            // matrixSpiral [row_start][col] = inputArray[in];
            // in++;
            // }

            if(in < spiralOrderArray.length){
            spiralOrderArray[in] = numbers[row_start][col];
            in++;
            }else{
                
            }

            System.out.print(numbers[row_start][col]+ " ");
        }
        row_start++;

        // row start to row end via col end 
        for (int row = row_start; row <= row_end; row++){
            System.out.print(numbers[row][col_end]+" ");
            if(in < spiralOrderArray.length){
            spiralOrderArray[in] = numbers[row][col_end];
            in++;
            }else{
                
            }
            
            // if(row< matrixSpiral.length && col_end< matrixSpiral[0].length && in <12){
            // matrixSpiral[row][col_end] = inputArray[in];
            // in++;
            // }
            
        //     for (int i = 0; i < r; i++) {
        //         for (int j = 0; j < c; j++) {
        //     if(i< matrixSpiral.length && j< matrixSpiral[0].length){
        //     matrixSpiral[row][col_end] = inputArray[i * c + j];
            
        //     }
        // }}
                
        }
        col_end--;
        

        // col end to col start via row end 
        for(int col = col_end; col>=col_start; col--){
            System.out.print(numbers[row_end][col]+" ");
            if(in < spiralOrderArray.length){
                spiralOrderArray[in] = numbers[row_end][col];
                in++;
                }else{
                   
            }
            
        //     for (int i = 0; i < r; i++) {
        //         for (int j = 0; j < c; j++) {
        //     if(i< matrixSpiral.length && j< matrixSpiral[0].length){
        //     matrixSpiral[row_end][col] = inputArray[i * c + j];
           
        //     }
        // }}

        // if(row_end< matrixSpiral.length && col< matrixSpiral[0].length && in <12 ){
        // matrixSpiral[row_end][col] = inputArray[in];
        // in++;
        // }
            
        }
        row_end--;
        

        // row end to row start via col start
        for (int row = row_end; row >= row_start; row--){
            System.out.print(numbers[row][col_start]+" ");
            if(in < spiralOrderArray.length){
                spiralOrderArray[in] = numbers[row][col_start];
                in++;
                }else{
                    
            }
            
        //     for (int i = 0; i < r; i++) {
        //         for (int j = 0; j < c; j++) {
        //     if(i< matrixSpiral.length && j< matrixSpiral[0].length){
        //     matrixSpiral[row][col_start] = inputArray[i * c + j];
           
        //     }
        // }}

        // if(row< matrixSpiral.length && col_start< matrixSpiral[0].length && in < 12){
        // matrixSpiral[row][col_start] = inputArray[in];
        // in++;
        // }
        }
        col_start++;

       
        
        }
        System.out.println();
        // question ends here 

        //trying to convert output as i d array and then converting it to 2 d array and printing its matrix
        // print 1d array 
        System.out.println("Length of spiralOrderArray: " + spiralOrderArray.length);
        System.out.println("Value of 'in': " + in);
        System.out.println("printing 1 d array");
        for (int i=0; i<= spiralOrderArray.length - 1; i++){
            System.out.print(spiralOrderArray[i]+" ");
        }
        System.out.println();
        //create a new 2 d array 
        int [][] newNumbers = new int[r][c];

        // take 1 d array as input numbers in 2 d array 
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                newNumbers[i][j] = spiralOrderArray[i * c + j];
            }
        } 

        // printing new array 
        System.out.println("printing spiral array matrix");
        for ( int i =0 ; i < r; i++){
            for (int j =0; j< c; j++){
                System.out.print( newNumbers[i][j]+" ");
                 
            }
            System.out.println();
 
        }

        // // take 1 d input array as input numbers in 2 d array 
        // for (int i = 0; i < r; i++) {
        //     for (int j = 0; j < c; j++) {
        //         matrixSpiral[i][j] = inputArray[i * c + j];
        //     }
        // } 

         // printing 2 d spiral array 
         System.out.println("printing spiral matrix ");
        for ( int i =0 ; i < r; i++){
            for (int j =0; j< c; j++){
                System.out.print( matrixSpiral[i][j]+" ");
                 
            }
            System.out.println();
 
        }


    }
    
}
