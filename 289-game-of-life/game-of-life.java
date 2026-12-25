class Solution {
    public void gameOfLife(int[][] board) {
         int m = board.length;
        int n = board[0].length;

        int[][] copy = new int[m][n];

        for(int i = 0; i < m; i++)
            copy[i] = board[i].clone();

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                int live = 0;

                for(int r = -1; r <= 1; r++) {
                    for(int c = -1; c <= 1; c++) {
                        int x = i + r, y = j + c;

                        if(x >= 0 && x < m && y >= 0 && y < n)
                            if(!(r == 0 && c == 0))
                                live += copy[x][y];
                    }
                }

                if(copy[i][j] == 1) {
                    if(live < 2 || live > 3)
                        board[i][j] = 0;
                } else {
                    if(live == 3)
                        board[i][j] = 1;
                }
            }
        }
    }
}