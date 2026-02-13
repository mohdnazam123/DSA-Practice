public class nQueensboolean {
    public static boolean nQueensboolean(char board[][], int row) {
        //base
        if(row == board.length){
            //printoard(board);
            count++;
            return true;
        }
        // column loop
        for(int j=0; j<board.length; j++) {
            if(isSafe(board, row, j)){
                board[row][j] = 'Q';
                if(nQueens(board, row+1)){
                    return true;

                }
                board[row][j] = 'x';

            }
        }

        return false;

        
    }
    
}
