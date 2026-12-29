class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] row = new boolean[9][10];
        boolean[][] column = new boolean[9][10];
        boolean[][] sub = new boolean[9][10];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') continue;

                int num = board[i][j] - '0';
                int box = (i / 3) * 3 + j / 3;

                if (row[i][num] || column[j][num] || sub[box][num]) {
                    return false;
                }

                row[i][num] = true;
                column[j][num] = true;
                sub[box][num] = true;
            }
        }
        return true;
    }
}