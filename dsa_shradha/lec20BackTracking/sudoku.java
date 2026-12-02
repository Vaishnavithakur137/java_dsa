package lec20BackTracking;

public class sudoku {
    // is safe function (check row , col, grid)
    public boolean isSafe(char [][] board , int row , int col, int number ){
        // row & column 
        for (int i=0; i<board.length; i++){
            if(board[i][col] == (char)(number +'0')){
                return false ;
            }
            if(board[row][i] == (char)(number +'0')){
                return false ;
            }
        }

        // grid 
        int startRow = (row/3) * 3;
        int startCol = (col/3) * 3;
        for (int i =startRow; i< startRow+3; i++){
            for (int j = startCol; j< startCol+3; j++){
                if(board [i][j] == (char)(number +'0')){
                    return false;
                }
            }
        }
        return true ;
    }

    // helper function to return true or false for valid and invalid solution 
    public boolean helper (char [][] board , int row , int col ){ 
        if (row == board.length){
            return true;
        }
        // new row and col for next recursion 
        int nrow = 0;
        int ncol = 0;
        // if column is not last i.e. we are in between 
        if (col != board.length -1 ){
            // row will remain same and we will iterate through column
            nrow = row;  
            ncol = col +1;
        }else {
            nrow = row +1;
            ncol = 0;
        }
        //if number is present then do nothing and if not present then do something 
        if (board[row][col] != '.'){
            // if present then call helper again 
            if(helper(board, nrow, ncol)){
                return true ;
            }
        }else {
            // number not present then place 
            for (int i=1;i<=9;i++){
                if(isSafe(board, row , col, i)){
                    board[row][col] = (char)(i+'0');
                    if(helper(board, nrow, ncol)){
                        return true;
                    }else {
                        board[row][col] = '.';
                    }
                }
            }
        }
        return false ;
    }

    public void solveSudoku(char[][] board) {
        helper(board, 0, 0);
        
    }

    
}
