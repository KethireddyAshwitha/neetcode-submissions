class Solution {
    public boolean isValidSudoku(char[][] board) {
        int n = board.length;
        int m = board[0].length;

        // row
        for (int i = 0; i < n; i++) {
            boolean flag = isValidRow(i, 0, m, board);
            if (!flag)
                return false;
        }

        // col
        for (int i = 0; i < m; i++) {
            boolean flag = isValidCol(i, n, board);
            if (!flag)
                return false;
        }

        // 3*3
        int i = 0;
        while (i < n) {
            int j = 0;
            while (j < m) {
                boolean flag = isValidMat(i, j, board);
                if (!flag) {
                    return false;
                }
                j += 3;
            }
            i += 3;
        }

        return true;
    }

    public boolean isValidMat(int i, int j, char[][] board) {
        int m = j + 3;
        int n = i + 3;
        int k = j;
        Set<Character> set = new HashSet<>();

        while (i < n) {
            j = k;
            while (j < m) {
                if (board[i][j] != '.' && set.contains(board[i][j])) {
                    return false;
                }
                set.add(board[i][j]);
                //System.out.println(i + " " + j);
                j++;
            }
            i++;
        }

        return true;
    }

    public boolean isValidRow(int i, int j, int m, char[][] board) {
        Set<Character> set = new HashSet<>();

        while (j < m) {
            if (board[i][j] != '.' && set.contains(board[i][j])) {
                return false;
            }
            set.add(board[i][j]);
            j++;
        }

        return true;
    }

    public boolean isValidCol(int i, int m, char[][] board) {
        Set<Character> set = new HashSet<>();
        int j = 0;
        while (j < m) {
            if (board[j][i] != '.' && set.contains(board[j][i])){
                return false;
            }

            set.add(board[j][i]);
            j++;
        }

        return true;
    }
}
