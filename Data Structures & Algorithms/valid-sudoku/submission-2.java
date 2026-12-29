class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Integer, HashSet<Character>> row = new HashMap<>();
        HashMap<Integer, HashSet<Character>> column = new HashMap<>();
        HashMap<Integer, HashSet<Character>> sub = new HashMap<>();

        //khởi tạo key = dòng,cột,sub 
        for (int i = 0; i < 9; i++) {
           row.put(i, new HashSet<>());
        }  
        for (int i = 0; i < 9; i++) {
           column.put(i, new HashSet<>());
        }  
        for (int i = 0; i < 9; i++) {
           sub.put(i, new HashSet<>());
        }  

     //
        for (int i = 0; i < board.length; i++){
            for (int j = 0; j < board.length; j++){
                if(board[i][j] == '.') continue;
                if (row.get(i).contains(board[i][j])) return false;
                row.get(i).add(board[i][j]);
                if(column.get(j).contains(board[i][j])) return false;
                column.get(j).add(board[i][j]);
                int temp = j/3 + i - i%3;
                if(sub.get(temp).contains(board[i][j])) return false;
                sub.get(temp).add(board[i][j]);
            }
        }
        return true;
    }
}
