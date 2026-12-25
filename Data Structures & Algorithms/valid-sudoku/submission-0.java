class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashMap<Character, Character> map1 = new HashMap<>();
        HashMap<Character, Character> map2 = new HashMap<>();
        HashMap<Character, Character> map3 = new HashMap<>();

        // Kiểm tra dòng
        for (int i = 0; i < 9; i++) {
            map1.clear();

            for (int j = 0; j < 9; j++) {
                if (board[i][j] == '.') {
                    continue;
                }
                if (!map1.containsKey(board[i][j])) {
                    map1.put(board[i][j], board[i][j]);
                    continue;
                }
                return false;
            }
        }

        // Kiểm tra cột
        for (int i = 0; i < 9; i++) {
            map2.clear();

            for (int j = 0; j < 9; j++) {
                if (board[j][i] == '.') {
                    continue;
                }
                if (!map2.containsKey(board[j][i])) {
                    map2.put(board[j][i], board[j][i]);
                    continue;
                }
                return false;
            }
        }

        // Kiểm tra sub sudoku
        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                map3.clear();

                for (int r = i; r < i + 3; r++) {
                    for (int c = j; c < j + 3; c++) {
                        if (board[r][c] == '.') {
                            continue;
                        }
                        if (!map3.containsKey(board[r][c])) {
                            map3.put(board[r][c], board[r][c]);
                            continue;
                        }
                        return false;
                    }
                }
            }
        }

        return true;
    }
}