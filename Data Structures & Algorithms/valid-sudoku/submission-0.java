class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character> colSet = new HashSet<>();
        Set<Character> rowSet = new HashSet<>();
        Set<Character> cubeSet = new HashSet<>();

        for(int row = 0; row < 9; row++){
            for(int col = 0; col < 9; col++){
                if(board[row][col] == '.') continue;
                if(!colSet.add(board[row][col])) return false;
            }
            colSet = new HashSet<>();
        }

        for(int col = 0; col < 9; col++){
            for(int row = 0; row < 9; row++){
                if(board[row][col] == '.') continue;
                if(!rowSet.add(board[row][col])) return false;
            }
            rowSet = new HashSet<>();
        }

        for(int row = 0; row < 9; row+=3){
            for(int col = 0; col < 9; col+=3){
                for(int colCube = 0; colCube < 3; colCube++){
                    for(int rowCube = 0; rowCube < 3; rowCube++){
                        if(board[row+rowCube][col+colCube] == '.') continue;
                        if(!cubeSet.add(board[row+rowCube][col+colCube])) return false;
                    }
                }
                cubeSet = new HashSet<>();
            }
        }

        return true;
    }
}
